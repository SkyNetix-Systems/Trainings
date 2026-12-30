class Student{  // default specificier - package level
	// data members
    int sid; // instance - object - Heap
    String sname; // instance
    double gpa; // instance
    static String university = "Stanford"; // class - Class Area

	// methods - setter & getter 
    public void setStudent(int id, String name, double avg){  // local variables - Stack
    	sid = id;
    	sname = name;
        gpa = avg;
    }

    public void getStudent(){
    	System.out.println(sid+"  "+sname+"  "+gpa);
    }

}



// Heap - objects -

// Class Area / Method Area

// Stack Area  - local