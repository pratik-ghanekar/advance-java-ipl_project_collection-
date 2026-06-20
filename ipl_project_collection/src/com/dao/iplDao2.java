package com.dao;

import com.entity.player;
public class iplDao2 {
	
	private player[] ipl_db2 = {
	        new player(1,"Rohit Sharma",6211,36,"MI"),
	        new player(2,"Suryakumar Yadav",3249,32,"MI"),
	        new player(3,"Ishan Kishan",2324,25,"MI")
	};
	
	public player[] getAllplayer(){
				
		return ipl_db2;
	}

}
