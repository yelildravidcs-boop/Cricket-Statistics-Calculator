package controller;

import model.StatsModel;
import view.StatsView;

public class StatsController {

    private StatsModel model;
    private StatsView view;

    public StatsController(StatsModel model, StatsView view) {
        this.model = model;
        this.view = view;
    }

    public void processStats() {

        int runs = view.getRuns();
        int balls = view.getBalls();

        model.setRuns(runs);
        model.setBalls(balls);

        model.calculateStrikeRate();
        model.calculateRunRate();

        view.displayResult(
                model.getRuns(),
                model.getBalls(),
                model.getStrikeRate(),
                model.getRunRate()
        );
    }
}
