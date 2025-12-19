package service;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import Model.Tasks;

public class TaskManager {
	static ArrayList <Tasks> tasks = new  ArrayList<Tasks>();
	String location="C:\\Users\\Administrator\\eclipse-workspace\\TaskApp\\File\\tasks.txt";
	
	public void loadTasks() {
		
		Tasks t1=new Tasks();
		t1.setTaskId(1);
		t1.setTaskName("Assignment work");
		t1.setPriority("LOW");
		
		Tasks t2=new Tasks();
		t2.setTaskId(2);
		t2.setTaskName("Home work");
		t2.setPriority("HIGH");
		
		
		tasks.add(t1);
		tasks.add (t2);
	}
	

			public void addTask(String name,String priority) {
				
				for (int i = 0; i < tasks.size(); i++) {
					
						Tasks task=new Tasks();
						task.setTaskName(name);
						task.setPriority(priority);
						task.setTaskId(i+1);
						tasks.add (task);
					
						break;
					
				}
				
				
			}
			
			public void viewAllTasks() {
				for (int i = 0; i < tasks.size(); i++) {
					
						System.out.println(tasks.get(i).getTaskId()  + " | " + tasks.get(i).getTaskName()
								+ " | " + tasks.get(i).getPriority());
					}
				}

			
			
			public boolean serachTasks(String keyword) {
				for (int i = 0; i < tasks.size(); i++) {
					if (tasks.get(i).getTaskName().toLowerCase().contains(keyword.toLowerCase())) {
						System.out.println(tasks.get(i).getTaskId()  + " | " + tasks.get(i).getTaskName()
								+ " | " + tasks.get(i).getPriority());
						return true;
					}
				}
				return false;
			}
			
			public void saveFileOnExit() throws IOException {
				File obj = new File(location);

				if (obj.createNewFile()) {
					System.out.println(obj.getName() + " : file is created!");
				} else {
					System.out.println(obj.getName() + " : file is already existed!");
				}

				FileWriter myFile = new FileWriter(location);

				for (int i = 0; i < tasks.size(); i++) {
					if (tasks.get(i)!= null) {
						myFile.write(
								tasks.get(i).getTaskId() + " | " + tasks.get(i).getTaskName() + " | " + tasks.get(i).getPriority() + "\n");
					}
				}

				myFile.close();

				System.out.println("File is writes !");
			}

}
