import java.util.*;

public class Trial {
	public static void main(String[] args) {
		HashMap<String, List<String>> companyMap = new HashMap<>();

		companyMap.put("TCS", Arrays.asList("Ravi", "Sneha", "Amit"));
		companyMap.put("Infosys", Arrays.asList("Priya", "Karan", "Meena"));
		companyMap.put("Wipro", Arrays.asList("Vikas", "Neha", "Raj"));
		companyMap.put("HCL", Arrays.asList("Ankit", "Divya", "Kunal"));
		companyMap.put("Cognizant", Arrays.asList("Rohit", "Sita", "Ram"));

		System.out.println("Company - Employees Map:");
		for (HashMap.Entry<String, List<String>> entry : companyMap.entrySet()) {
			System.out.println(entry.getKey() + " → " + entry.getValue());
		}

		String companyToCheck = "Cognizant";
		String empToFind = "Ram";

		if (!companyMap.containsKey(companyToCheck)) {
			System.out.println(companyToCheck + " not found! Adding new company entry...");
			companyMap.put(companyToCheck, new ArrayList<>(Arrays.asList("Ram", "Shyam", "Geeta")));
		} else {
			List<String> employees = companyMap.get(companyToCheck);
			if (employees.contains(empToFind)) {
				System.out.println(empToFind + " is working in " + companyToCheck);
			} else {
				System.out.println(empToFind + " is not found in " + companyToCheck);
			}
		}
	}
}
