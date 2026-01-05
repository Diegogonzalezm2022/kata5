package software.ulpgc.kata5.application.alfa;

import software.ulpgc.kata5.application.Deserializer;
import software.ulpgc.kata5.application.MainFrame;
import software.ulpgc.kata5.application.RemoteStore;
import software.ulpgc.kata5.architecture.model.Movie;
import software.ulpgc.kata5.architecture.modelview.Histogram;
import software.ulpgc.kata5.architecture.task.HistogramBuilder;

import java.util.stream.Stream;

public class Main {
    static void main() {
        MainFrame.create()
                .display(histogramOf(movies()))
                .setVisible(true);
    }

    private static Histogram histogramOf(Stream<Movie> movies) {
        return HistogramBuilder.with(movies)
                .title("Movies per year")
                .x("Years")
                .y("Count")
                .legend("Movies")
                .build(Movie::year);
    }

    private static Stream<Movie> movies() {
        return new RemoteStore(Deserializer::fromTsv)
                .movies()
                .filter(movie -> movie.year() >1900)
                .filter(movie -> movie.year()<2025);
    }
}
