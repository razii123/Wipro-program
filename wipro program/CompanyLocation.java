public class CompanyLocation{
    public static void main(String[] args){
        if (args.length !=2){
            System.out.println("Enter : please pass exactly two command-line arguments.");
            System.out.println("Usage: java CompanyLocation <CompanyName> <Location>");
            return;
        }
        String companyName = args[0];
        String location = args[1];
        System.out.println(CompanyName + "Technologies" + location);
    }

    @Override
    public String toString() {
        return "CompanyLocation []";
    }
}