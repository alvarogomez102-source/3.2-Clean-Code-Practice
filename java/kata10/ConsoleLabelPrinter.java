public class ConsoleLabelPrinter implements LabelPrinter {
    @Override
    public void print(String label) {
        System.out.println("LABEL " + label);
    }
}
