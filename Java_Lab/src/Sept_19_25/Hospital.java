package Sept_19_25;

public class Hospital {
	String patientName;
	String condition;
	String reportDate;
	String doctorNotes;
	public Hospital(String patientName, String condition, String reportDate, String doctorNotes) {
		this.patientName = patientName;
		this.condition = condition;
		this.reportDate = reportDate;
		this.doctorNotes = doctorNotes;
	}
	public Hospital(Hospital h,String reportDate,String doctorNotes) {
		this.patientName = h.patientName;
		this.condition = h.condition;
		this.reportDate = reportDate;
		this.doctorNotes = doctorNotes;
		
	}
	
	public String display() {
		return "Name:"+patientName+
				"\ncondition"+condition+
				"\nreportDate"+reportDate+
				"\ndoctorNotes"+doctorNotes+
				"\n\n";
	}
	
	
	
}
