package software.ulpgc.kata5.application.beta;

import software.ulpgc.kata5.application.*;
import software.ulpgc.kata5.architecture.model.Movie;
import software.ulpgc.kata5.architecture.modelview.Histogram;
import software.ulpgc.kata5.architecture.task.HistogramBuilder;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.stream.Stream;

public class Main {
    private static final File database=new File("movies.db");

    static void main() throws SQLException {
        try (Connection connection=OpenConnection()) {
            importDatabaseFromRemoteIfRequiredWith(connection);
            Stream<Movie> movieStream = new DatabaseStore(connection).movies()
                    .filter(movie -> movie.year() > 1900)
                    .filter(movie -> movie.year() < 2025);
            MainFrame.create()
                    .display(histogramOf(movieStream))
                    .setVisible(true);
        }
    }

    private static void importDatabaseFromRemoteIfRequiredWith(Connection connection) throws SQLException {
        if (database.length()>0) return;
        new DatabaseRecorder(connection).record(new RemoteStore(Deserializer::fromTsv).movies());
    }

    private static Connection OpenConnection() throws SQLException {
        Connection connection = DriverManager.getConnection("jdbc:sqlite:" + database.getAbsolutePath());
        connection.setAutoCommit(false);
        return connection;
    }

    private static Histogram histogramOf(Stream<Movie> movies) {
        return HistogramBuilder.with(movies)
                .title("Movies per year")
                .x("Years")
                .y("Count")
                .legend("Movies")
                .build(Movie::year);
    }
}
