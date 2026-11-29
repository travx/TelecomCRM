package com.datastax.telecomcrm;


public class GenerateMessages {

	public static void main(String[] args) throws InterruptedException {
		DataFactory df = new DataFactory();
		//DataStaxCluster dse = new DataStaxCluster(new String[]{"node0", "node1", "node2"}, "telecom");
		DataStaxCluster dse = new DataStaxCluster(new String[]{"node0"}, "telecom");
		//DataStaxCluster dse = new DataStaxCluster(new String[]{"127.0.0.1"}, "telecom");
		
		for (int i=0; i<100000; i++){
				Message m = df.createMessage();
				Notification n = df.createNotification(m);
				Inbox in = df.createInbox(m);
				dse.saveData(m, n, in);
		}
		
		System.out.println("Data load complete.");
		//Wait 10 seconds for pending callbacks to complete.
		Thread.sleep(10000);
		dse.printStats();
		System.exit(0);

	}

}
