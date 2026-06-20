package com.dao;

import java.util.ArrayList;
import java.util.List;

import com.entity.player;
public class iplDao {
	
	private List<player> ipl_db=null;
	
	
	public List<player> getAllplayer(){
		
		ipl_db=new ArrayList<>();
		
		ipl_db.add(new player(1,"Rohit Sharma",6211,36,"MI"));
		ipl_db.add(new player(2,"Suryakumar Yadav",3249,32,"MI"));
		ipl_db.add(new player(3,"Ishan Kishan",2324,25,"MI"));
		ipl_db.add(new player(4,"Hardik Pandya",2309,30,"MI"));
		ipl_db.add(new player(5,"Tilak Varma",1156,21,"MI"));
		ipl_db.add(new player(6,"Tim David",850,28,"MI"));
		ipl_db.add(new player(7,"Jasprit Bumrah",120,30,"MI"));
		ipl_db.add(new player(8,"Piyush Chawla",650,35,"MI"));
		ipl_db.add(new player(9,"Jason Behrendorff",75,33,"MI"));
		ipl_db.add(new player(10,"Akash Madhwal",40,29,"MI"));
		ipl_db.add(new player(11,"Nehal Wadhera",350,22,"MI"));

		
		ipl_db.add(new player(12,"Aiden Markram",995,29,"SRH"));
		ipl_db.add(new player(13,"Rahul Tripathi",2071,32,"SRH"));
		ipl_db.add(new player(14,"Abhishek Sharma",1377,23,"SRH"));
		ipl_db.add(new player(15,"Heinrich Klaasen",1100,32,"SRH"));
		ipl_db.add(new player(16,"Mayank Agarwal",2597,32,"SRH"));
		ipl_db.add(new player(17,"Glenn Phillips",600,27,"SRH"));
		ipl_db.add(new player(18,"Bhuvneshwar Kumar",300,33,"SRH"));
		ipl_db.add(new player(19,"T Natarajan",95,32,"SRH"));
		ipl_db.add(new player(20,"Umran Malik",25,24,"SRH"));
		ipl_db.add(new player(21,"Marco Jansen",210,23,"SRH"));
		ipl_db.add(new player(22,"Washington Sundar",450,24,"SRH"));

	
		ipl_db.add(new player(23,"Sanju Samson",3888,29,"RR"));
		ipl_db.add(new player(24,"Jos Buttler",3223,33,"RR"));
		ipl_db.add(new player(25,"Yashasvi Jaiswal",1607,22,"RR"));
		ipl_db.add(new player(26,"Riyan Parag",1173,22,"RR"));
		ipl_db.add(new player(27,"Shimron Hetmyer",1135,27,"RR"));
		ipl_db.add(new player(28,"Dhruv Jurel",350,23,"RR"));
		ipl_db.add(new player(29,"Ravichandran Ashwin",800,37,"RR"));
		ipl_db.add(new player(30,"Trent Boult",180,34,"RR"));
		ipl_db.add(new player(31,"Yuzvendra Chahal",900,33,"RR"));
		ipl_db.add(new player(32,"Sandeep Sharma",250,30,"RR"));
		ipl_db.add(new player(33,"Avesh Khan",120,27,"RR"));

		
		ipl_db.add(new player(34,"MS Dhoni",5082,42,"CSK"));
		ipl_db.add(new player(35,"Ruturaj Gaikwad",2380,27,"CSK"));
		ipl_db.add(new player(36,"Devon Conway",950,32,"CSK"));
		ipl_db.add(new player(37,"Ajinkya Rahane",4400,35,"CSK"));
		ipl_db.add(new player(38,"Shivam Dube",1502,30,"CSK"));
		ipl_db.add(new player(39,"Ravindra Jadeja",2800,35,"CSK"));
		ipl_db.add(new player(40,"Moeen Ali",1100,36,"CSK"));
		ipl_db.add(new player(41,"Deepak Chahar",210,31,"CSK"));
		ipl_db.add(new player(42,"Matheesha Pathirana",50,21,"CSK"));
		ipl_db.add(new player(43,"Tushar Deshpande",85,28,"CSK"));
		ipl_db.add(new player(44,"Maheesh Theekshana",45,24,"CSK"));
		
		return ipl_db;
	}

}
