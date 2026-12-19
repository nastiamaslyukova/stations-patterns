package by.bch.stations;

import java.util.List;

/** Форматирует список станций в JSON-массив. */
public class JsonFormat implements ReportFormat {

    @Override
    public String format(List<Station> stations) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < stations.size(); i++) {
            Station s = stations.get(i);
            sb.append("  {\"name\":\"")
                    .append(escape(s.getName()))
                    .append("\",\"type\":\"")
                    .append(s.getType())
                    .append("\",\"tracks\":")
                    .append(s.getTracks())
                    .append("}");
            if (i < stations.size() - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }
        sb.append("]");
        return sb.toString();
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}