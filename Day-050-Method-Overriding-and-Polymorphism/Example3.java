// Day 050 · Method Overriding and Polymorphism
// Overriding rules: covariant return, wider access, static hiding
// Run: java Example3.java        (or: javac Example3.java && java Example3)
class Report {
    Report copy() { return new Report(); }
    protected String title() { return "Report"; }
    static String category() { return "generic"; }
}

class EnergyReport extends Report {
    @Override
    EnergyReport copy() { return new EnergyReport(); }           // covariant return type

    @Override
    public String title() { return "Energy Report"; }             // wider access is allowed

    static String category() { return "energy"; }                 // HIDES, does not override
}

public class Example3 {
    public static void main(String[] args) {
        Report r = new EnergyReport();
        System.out.println("title(): " + r.title());
        System.out.println("copy() class: " + r.copy().getClass().getSimpleName());
        System.out.println("Report.category(): " + Report.category() + ", EnergyReport.category(): " + EnergyReport.category());
        EnergyReport e = new EnergyReport().copy();                  // no cast needed thanks to covariance
        System.out.println("copy without cast: " + e.title());
    }
}
