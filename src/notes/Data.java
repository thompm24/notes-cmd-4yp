package notes;

import java.util.List;
import java.util.Map;

public class Data {
	String name;
	Map<String, List<?>> table;
	
	public Data(String name, Map<String, List<?>> table) {
		this.name = name;
		this.table = table;
	}
	
	public void addColumn(String header, List<?> values) {
		this.table.put(header, values);
	}
	public List<?> getColumn(String header) {
		return this.table.get(header);
	}
}
