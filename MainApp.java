import controller.StatsController;
import model.StatsModel;
import view.StatsView;

public class MainApp {
    public static void main(String[] args) {

        StatsModel model = new StatsModel();
        StatsView view = new StatsView();
        StatsController controller = new StatsController(model, view);

        controller.processStats();
    }
}
