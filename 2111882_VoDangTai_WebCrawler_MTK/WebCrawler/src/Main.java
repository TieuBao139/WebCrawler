import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class Main {

    public static void main(String[] args) throws SQLException, IOException {
        DB db = DB.getInstance(); 
        db.runSql2("TRUNCATE Record;"); 
        processPage("http://www.dlu.edu.vn");
    }

    public static void processPage(String URL) throws SQLException, IOException {
        DB db = DB.getInstance(); 

        String sql = "SELECT * FROM Record WHERE URL = '" + URL + "'";
        ResultSet rs = db.runSql(sql);

        if (!rs.next()) { 
            sql = "INSERT INTO `Crawler`.`Record` (`URL`) VALUES (?);";
            PreparedStatement stmt = db.conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, URL);
            stmt.execute();

            Document doc = Jsoup.connect(URL).get();

            if (doc.text().toLowerCase().contains("research")) {
                System.out.println(" Found keyword 'research' at: " + URL);
            }

            Elements questions = doc.select("a[href]");
            for (Element link : questions) {
                if (link.attr("href").contains("dlu.edu.vn")) {
                    processPage(link.attr("abs:href"));
                }
            }
        }
    }
}
