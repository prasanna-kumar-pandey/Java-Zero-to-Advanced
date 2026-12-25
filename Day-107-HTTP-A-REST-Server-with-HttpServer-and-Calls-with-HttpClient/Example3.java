// Day 107 · HTTP: A REST Server with HttpServer and Calls with HttpClient
// Building and reading simple JSON by hand (and why libraries exist)
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Example3 {
    record Device(String id, String type, double ratedKw, boolean online) {
        String toJson() {
            return String.format("{\"id\":\"%s\",\"type\":\"%s\",\"ratedKw\":%s,\"online\":%b}", id, type, ratedKw, online);
        }
    }

    static Map<String, String> parseFlat(String json) {               // only for flat, simple objects!
        Map<String, String> m = new LinkedHashMap<>();
        Matcher mt = Pattern.compile("\"(\\w+)\"\\s*:\\s*(\"[^\"]*\"|[^,}]+)").matcher(json);
        while (mt.find()) m.put(mt.group(1), mt.group(2).replace("\"", "").trim());
        return m;
    }

    public static void main(String[] args) {
        List<Device> devices = List.of(new Device("INV-1", "inverter", 5.0, true), new Device("BAT-1", "battery", 10.0, false));
        String json = devices.stream().map(Device::toJson).reduce((a, b) -> a + "," + b).map(s -> "[" + s + "]").orElse("[]");
        System.out.println("serialised: " + json);

        String incoming = "{ \"id\": \"PV-9\", \"type\": \"solar\", \"ratedKw\": 7.2, \"online\": true }";
        Map<String, String> f = parseFlat(incoming);
        Device d = new Device(f.get("id"), f.get("type"), Double.parseDouble(f.get("ratedKw")), Boolean.parseBoolean(f.get("online")));
        System.out.println("parsed: " + d);
        System.out.println("Real projects: Jackson -> new ObjectMapper().readValue(json, Device.class)");
    }
}
