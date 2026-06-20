package com.controller;

import java.util.List;

import com.entity.player;
import com.service.iplService;

public class iplController {
	public static void main(String[] args) {
		iplService iplservice= new iplService();
		List<player> allplayer = iplservice.getAllplayer();
		allplayer.forEach(p-> System.out.println("name = "+p.getPname()+", team = "+p.getTname()));
	}

}
