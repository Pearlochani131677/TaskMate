package com.sgt.test;

import com.sgt.test.Practice.Engine;
import com.sgt.test.Practice.Train;
import com.sgt.test.Revision.Instagram;
import com.sgt.test.Revision.Message;
import com.sgt.test.Revision.SenderService;
import com.sgt.test.Revision.Whatsapp;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class TestApplication {

	public static void main(String[] args) {

		ApplicationContext applicationContext=SpringApplication.run(TestApplication.class, args);
		System.out.println("Hello World");

		Bike b=applicationContext.getBean(Bike.class);
		Car c=applicationContext.getBean(Car.class);
//		Bike bike =new Bike();
//		Car car=new Car();
		//Loosely coupled with car and bike
		Traveller t=new Traveller(b);
		t.startjourney();


		//Practice Q 2 where train can start only after engine is started
		Train train=applicationContext.getBean(Train.class);
		//Engine e=applicationContext.getBean(Engine.class);
//		Engine e=new Engine();
//        Train s = new Train();
        train.start();


		Whatsapp w=applicationContext.getBean(Whatsapp.class);
		Instagram i=applicationContext.getBean(Instagram.class);
		SenderService s=new SenderService(w);

		s.sendmessage();
	}
}



/*
Engine was ade a component
Engine was pluggedin(autowired) in train
Spring boot said ki agar engine mai bana raha hu toh uske baharwale dabbe(train) ka control b mujhe chahiye
Baharwale ko bhi hume @Component bana diya
When u make it a component you hav bo right to call it by new Train
You will take the bean from ioc itself using getBean() method
*/