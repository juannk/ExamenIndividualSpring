package presentation;

import model.Measurement;
import service.MeasurementService;
import org.springframework.context.ApplicationContext;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/measurements")
public class MeasurementListServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        ApplicationContext context =
                (ApplicationContext) getServletContext().getAttribute("springContext");
        MeasurementService service = context.getBean(MeasurementService.class);

        List<Measurement> list = service.getAll();
        for (Measurement m : list) {
            resp.getWriter().println(
                    "ID:" + m.getId() +
                            " TS:" + m.getTimestamp() +
                            " VAL:" + m.getValor() +
                            " DEVICE:" + m.getAssetId() + "<br>"
            );
        }
    }
}