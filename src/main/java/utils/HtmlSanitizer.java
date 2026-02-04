package utils;

import org.jsoup.Jsoup;
import org.jsoup.safety.Safelist;

public class HtmlSanitizer 
{

	public static String sanitize(String html) {

Safelist safelist = Safelist.none()
        .addTags("b", "strong", "i", "em", "ul", "ol", "li", "br")
        .addProtocols("a", "href"); // optional if links needed (you can remove)

        return Jsoup.clean(html, safelist);
    }
	private String convertBulletsToLines(String html) {
	    org.jsoup.nodes.Document doc = org.jsoup.Jsoup.parse(html);

	    for (org.jsoup.nodes.Element li : doc.select("li")) {
	        li.before("• " + li.html() + "<br>");
	        li.remove();
	    }

	    doc.select("ul, ol").remove();

	    org.jsoup.safety.Safelist safelist = org.jsoup.safety.Safelist.none()
	            .addTags("b", "strong", "i", "em", "br");

	    String result = org.jsoup.Jsoup.clean(doc.body().html(), safelist);

	    return result.replaceFirst("^<br>", "");
	}
}
