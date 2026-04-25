import java.io.IOException;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class Parser {

  public static Document getPage() throws IOException {

    String url = "https://pogoda.spb.ru/";
    Document page = Jsoup.parse(new URL(url), 3000);
    return page;
  }

  private static Pattern pattern = Pattern.compile("\\d{2}\\.\\d{2}");

  private static String getDateFormString(String stringDate) throws Exception {
    Matcher matcher = pattern.matcher(stringDate);
    if(matcher.find()) {
      return matcher.group();
    }
    throw new Exception("Не может выбрать дату из строки!");
  }

  private static int printValue (Elements values, int index) throws Exception {
    int iterationCount = 1;
      Element valueLine = values.get(index);
      boolean isMorning = valueLine.text().contains("Утро");
      boolean isDay = valueLine.text().contains("День");
      boolean isEvening = valueLine.text().contains("Вечер");

      if (isMorning) {
        iterationCount = 4;
      }
      if (isDay) {
        iterationCount = 3;
      }
      if (isEvening) {
        iterationCount = 2;
      }

      for (int i = 0; i < iterationCount; i++) {
        valueLine = values.get(index+i);
        for (Element td : valueLine.select("td")) {
          System.out.print(td.text() + "    ");
        }
        System.out.println();
      }
    return iterationCount;
  }

  public static void main(String[] args) throws Exception {
    //System.out.println(getPage());
    Document page = getPage();
    Element tableWth= page.select("table[class=wt]").first();
    //System.out.println(tableWth);
    org.jsoup.select.Elements names = tableWth.select("tr[class=wth]");
    org.jsoup.select.Elements values = tableWth.select("tr[valign=top]");
    int index = 0;
    for (Element name : names){
      String dateString = name.select("th[id=dt]").text();
      String date = getDateFormString(dateString);
      System.out.println();
      System.out.println(date + "   Явления  Темпиратура Давление Влажность Ветер");
      int iteretoinCount = printValue(values, index);
      index += iteretoinCount;
    }


  }
}
