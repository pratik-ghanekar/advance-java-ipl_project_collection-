package com.service;

import java.util.List;

import com.dao.iplDao;
import com.entity.player;

public class iplService {
	
	private List<player> ipl_db=null;
	private iplDao ipldao= null;
	
	public List<player> getAllplayer(){
		ipldao=new iplDao();
		List<player> ipl_db= ipldao.getAllplayer();
		return ipl_db;
	}
	}

