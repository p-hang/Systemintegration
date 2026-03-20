package se.yrgo.schedule.formatter;

/**
 * A factory to get a formatter (only HTML is implemented)
 */
public class FormatterFactory {

  private static Formatter XML_FORMATTER = new XmlFormatter();
  private static Formatter JSON_FORMATTER = new JsonFormatter();

    /**
     * Returns a formatter for the given contentType.
     * Throws an exception if the format is not supported.
     * @param contentType "json" or "xml"
     * @return The corresponding Formatter
     */
  public static Formatter getFormatter(String contentType) {
      if (contentType == null) {
          throw new IllegalArgumentException("Format parameter is required (json or xml)");
      }
    if (contentType.equalsIgnoreCase("xml")) {
      return XML_FORMATTER;
    } else if (contentType.equalsIgnoreCase("json")) {
      return JSON_FORMATTER;
    } else {
      throw new IllegalArgumentException("Format not supported: " + contentType);
    }
  }
}
