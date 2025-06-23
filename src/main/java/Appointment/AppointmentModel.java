package Appointment;

import java.security.Timestamp;
import java.sql.Date;

public class AppointmentModel {
		private int id;
		private String patientname;
		private int age;
		private String phone;
		private String doctorname;
		private Date date;
		
		
		
		
		public AppointmentModel(int id, String patientname, int age, String phone, String doctorname, Date date) {
			this.id = id;
			this.patientname = patientname;
			this.age = age;
			this.phone = phone;
			this.doctorname = doctorname;
			this.date = date;
		}




		public int getId() {
			return id;
		}




		public void setId(int id) {
			this.id = id;
		}




		public String getPatientname() {
			return patientname;
		}




		public void setPatientname(String patientname) {
			this.patientname = patientname;
		}




		public int getAge() {
			return age;
		}




		public void setAge(int age) {
			this.age = age;
		}




		public String getPhone() {
			return phone;
		}




		public void setPhone(String phone) {
			this.phone = phone;
		}




		public String getDoctorname() {
			return doctorname;
		}




		public void setDoctorname(String doctorname) {
			this.doctorname = doctorname;
		}




		public  Date getDate() {
			return date;
		}




		public void setDate(Date date) {
			this.date = date;
		}

		

	
}

