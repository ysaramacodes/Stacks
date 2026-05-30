package hw4;


public class StackDriver implements StackDriverInterface{
	
	@Override
	public StackInterface<String> createStack(StackType stackType, TestType stackTestType) {
		StackInterface<String> diff;
		if(stackType==StackDriverInterface.StackType.ArrayBasedStack) {
			diff = new ArrayBasedStack<String>();
		}else if(stackType==StackDriverInterface.StackType.LinkedStack) {
			diff = new LinkedStack<String>();
		}else {
			diff = new LinkedStack<String>();
		}
		
		
		if(stackTestType==StackDriverInterface.TestType.Pop) {
		for(int i=1; i <= 10000;i++) {
			diff.push("String " + i);
		}
		}else {
			for(int i=1; i <= 10000;i++) {
				diff.push("String " + i);
				diff.pop();
			}
			return diff;
		}
		return diff;
	}

	@Override
	public Object[] runTestCase(StackType stackType, TestType testType, int numberOfTimes) {
		TestTimes myTest = new TestTimes();
		Object [] arr = new Object[numberOfTimes*2+1];
		StackInterface<String> a;


		switch(testType) {
		case Pop:
			for(int i=0; i < numberOfTimes;i++) {
				a=createStack(stackType,testType);
				StackInterface<String> arrCopy =a.copy();
				long startTime =System.nanoTime();
				for(int j=1; j <=10000; j++) {
					a.pop();
				}
				long endTime = System.nanoTime();
				long time = endTime-startTime;
				StackInterface<String> copy2 =  a.copy();

				myTest.addTestTime(time);
				arr[2*i]=arrCopy;
				arr[2*i+1]=copy2;
			}
			break;
		case Push:
			for(int i=0; i < numberOfTimes;i++) {
				a=createStack(stackType,testType);
				StackInterface<String> arrCopy =a.copy();
				long startTime =System.nanoTime();
				for(int j=1; j <=10000; j++) {
					a.push("String" + i);
				}
				long endTime = System.nanoTime();
				long time = endTime-startTime;
				StackInterface<String> copy2 =  a.copy();

				myTest.addTestTime(time);
				arr[2*i]=arrCopy;
				arr[2*i+1]=copy2;
			}
		break;
		default:
			break;
			
	}
		arr[numberOfTimes*2]=myTest;
		return arr;
	}
	

	
	
	
	
	
	
	
	
	public static void main(String [] args) {
		LinkedStack<String> stack = new LinkedStack<String>();
		
			
		
		StackDriver sD = new StackDriver();
		TestTimes myTest = new TestTimes();
		Object [] arr;
		double sec = 0;
		double avg=0;
		double memUsed=0;
		System.out.println("TestType = Pop");
		//System.out.println("---------------------------");
	    sD.createStack(StackType.ArrayBasedStack,TestType.Pop);
		for(int i=1; i <= 10000;i++ ) {
			stack.pop();
			
		}
		//
		System.out.print("ArrayBasedStack   " );
		arr=sD.runTestCase(StackType.ArrayBasedStack,TestType.Pop, 10);
		TestTimes obj = (TestTimes)arr[arr.length-1];
		obj.setTimeUnits(TestTimesInterface.TimeUnits.MicroSeconds);
		for(int i=0; i <obj.getTestTimes().length; i++) {
			sec =(double)obj.getTestTimes()[i];
			avg +=(double)obj.getTestTimes()[i];
			String secRounded =String.format("%.3f", sec);
			//int a = i+1;
			//System.out.print( "Run      " + a);
			
			System.out.print(secRounded + "   ");
		}
		String testTimesAvg =String.format("%.3f", obj.getAverageTestTime());
		System.out.println(testTimesAvg + " (TIME, TIME AVG)");
		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
		for(int i=0; i <obj.getMemoryUsages().length; i++) {
			sec =(double)obj.getMemoryUsages()[i];
			avg +=(double)obj.getMemoryUsages()[i];
			String secRounded =String.format("%.3f", sec);
			int a = i+1;
			System.out.print(secRounded+ "   ");
			
		}
		//System.out.print("(Time)");
		//System.out.println(obj.getAverageTestTime());
		String memoryAvg =String.format("%.3f", obj.getAverageMemoryUsage());
		System.out.println(memoryAvg + " (MEMORY, MEMORY AVG)") ;
		System.out.println();
		
		//System.out.println("TestType = Pop");
		//System.out.println("---------------------------");
	    sD.createStack(StackType.LinkedStack,TestType.Pop);
		for(int i=1; i <= 10000;i++ ) {
			stack.pop();
			
		}
		//
		System.out.print("LinkedStack   " );
		arr=sD.runTestCase(StackType.LinkedStack,TestType.Pop, 10);
		// obj = (TestTimes)arr[arr.length-1];
		obj.setTimeUnits(TestTimesInterface.TimeUnits.MicroSeconds);
		for(int i=0; i <obj.getTestTimes().length; i++) {
			sec =(double)obj.getTestTimes()[i];
			avg +=(double)obj.getTestTimes()[i];
			String secRounded =String.format("%.3f", sec);
			//int a = i+1;
			//System.out.print( "Run      " + a);
			
			System.out.print(secRounded + "   ");
		}
		 testTimesAvg =String.format("%.3f", obj.getAverageTestTime());
		System.out.println(testTimesAvg + " (TIME, TIME AVG)");
		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
		for(int i=0; i <obj.getMemoryUsages().length; i++) {
			sec =(double)obj.getMemoryUsages()[i];
			avg +=(double)obj.getMemoryUsages()[i];
			String secRounded =String.format("%.3f", sec);
			int a = i+1;
			System.out.print(secRounded+ "   ");
			
		}
		//System.out.println(obj.getAverageTestTime());
		 memoryAvg =String.format("%.3f", obj.getAverageMemoryUsage());
		System.out.println(memoryAvg + " (MEMORY, MEMORY AVG)");
		System.out.println();
		
		
		sD.createStack(StackType.ArrayBasedStack,TestType.Pop);
		for(int i=1; i <= 10000;i++ ) {
			stack.pop();
			
		}
		//
		System.out.print("ArrayBasedStack   " );
		arr=sD.runTestCase(StackType.ArrayBasedStack,TestType.Pop, 10);
		TestTimes obj1 = (TestTimes)arr[arr.length-1];
		obj1.setTimeUnits(TestTimesInterface.TimeUnits.MilliSeconds);
		for(int i=0; i <obj1.getTestTimes().length; i++) {
			sec =(double)obj1.getTestTimes()[i];
			avg +=(double)obj1.getTestTimes()[i];
			String secRounded =String.format("%.3f", sec);
			//int a = i+1;
			//System.out.print( "Run      " + a);
			
			System.out.print(secRounded + "   ");
		}
		String testTimesAvg1 =String.format("%.3f", obj1.getAverageTestTime());
		System.out.println(testTimesAvg1 + " (TIME, TIME AVG)");
		obj1.setMemoryUnits(TestTimesInterface.MemoryUnits.Bytes);
		for(int i=0; i <obj1.getMemoryUsages().length; i++) {
			sec =(double)obj1.getMemoryUsages()[i];
			avg +=(double)obj1.getMemoryUsages()[i];
			String secRounded =String.format("%.3f", sec);
			int a = i+1;
			System.out.print(secRounded+ "   ");
			
		}
		//System.out.print("(Time)");
		//System.out.println(obj.getAverageTestTime());
		String memoryAvg1 =String.format("%.3f", obj1.getAverageMemoryUsage());
		System.out.println(memoryAvg1 + " (MEMORY, MEMORY AVG)") ;
		System.out.println();
		
		
		sD.createStack(StackType.ArrayBasedStack,TestType.Pop);
		for(int i=1; i <= 10000;i++ ) {
			stack.pop();
			
		}
		//
		System.out.print("ArrayBasedStack   " );
		arr=sD.runTestCase(StackType.LinkedStack,TestType.Pop, 10);
		TestTimes obj11 = (TestTimes)arr[arr.length-1];
		obj.setTimeUnits(TestTimesInterface.TimeUnits.MilliSeconds);
		for(int i=0; i <obj11.getTestTimes().length; i++) {
			sec =(double)obj11.getTestTimes()[i];
			avg +=(double)obj11.getTestTimes()[i];
			String secRounded =String.format("%.3f", sec);
			//int a = i+1;
			//System.out.print( "Run      " + a);
			
			System.out.print(secRounded + "   ");
		}
		String testTimesAvg11 =String.format("%.3f", obj11.getAverageTestTime());
		System.out.println(testTimesAvg11 + " (TIME, TIME AVG)");
		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.Bytes);
		for(int i=0; i <obj11.getMemoryUsages().length; i++) {
			sec =(double)obj11.getMemoryUsages()[i];
			avg +=(double)obj11.getMemoryUsages()[i];
			String secRounded =String.format("%.3f", sec);
			int a = i+1;
			System.out.print(secRounded+ "   ");
			
		}
		//System.out.print("(Time)");
		//System.out.println(obj.getAverageTestTime());
		String memoryAvg11 =String.format("%.3f", obj11.getAverageMemoryUsage());
		System.out.println(memoryAvg11 + " (MEMORY, MEMORY AVG)") ;
		System.out.println();
		
		
		
		sD.createStack(StackType.ArrayBasedStack,TestType.Pop);
		for(int i=1; i <= 10000;i++ ) {
			stack.pop();
			
		}
		//
		System.out.print("ArrayBasedStack   " );
		arr=sD.runTestCase(StackType.ArrayBasedStack,TestType.Pop, 10);
		TestTimes obj111 = (TestTimes)arr[arr.length-1];
		obj.setTimeUnits(TestTimesInterface.TimeUnits.NanoSeconds);
		for(int i=0; i <obj111.getTestTimes().length; i++) {
			sec =(double)obj111.getTestTimes()[i];
			avg +=(double)obj111.getTestTimes()[i];
			String secRounded =String.format("%.3f", sec);
			//int a = i+1;
			//System.out.print( "Run      " + a);
			
			System.out.print(secRounded + "   ");
		}
		String testTimesAvg111 =String.format("%.3f", obj111.getAverageTestTime());
		System.out.println(testTimesAvg111 + " (TIME, TIME AVG)");
		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.MegaBytes);
		for(int i=0; i <obj111.getMemoryUsages().length; i++) {
			sec =(double)obj111.getMemoryUsages()[i];
			avg +=(double)obj111.getMemoryUsages()[i];
			String secRounded =String.format("%.3f", sec);
			int a = i+1;
			System.out.print(secRounded+ "   ");
			
		}
		//System.out.print("(Time)");
		//System.out.println(obj.getAverageTestTime());
		String memoryAvg111 =String.format("%.3f", obj111.getAverageMemoryUsage());
		System.out.println(memoryAvg111 + " (MEMORY, MEMORY AVG)") ;
		System.out.println();
		
		
		sD.createStack(StackType.ArrayBasedStack,TestType.Pop);
		for(int i=1; i <= 10000;i++ ) {
			stack.pop();
			
		}
		//
		System.out.print("ArrayBasedStack   " );
		arr=sD.runTestCase(StackType.ArrayBasedStack,TestType.Pop, 10);
		TestTimes obj1111 = (TestTimes)arr[arr.length-1];
		obj.setTimeUnits(TestTimesInterface.TimeUnits.Seconds);
		for(int i=0; i <obj1111.getTestTimes().length; i++) {
			sec =(double)obj1111.getTestTimes()[i];
			avg +=(double)obj1111.getTestTimes()[i];
			String secRounded =String.format("%.3f", sec);
			//int a = i+1;
			//System.out.print( "Run      " + a);
			
			System.out.print(secRounded + "   ");
		}
		String testTimesAvg1111 =String.format("%.3f", obj1111.getAverageTestTime());
		System.out.println(testTimesAvg1111 + " (TIME, TIME AVG)");
		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
		for(int i=0; i <obj1111.getMemoryUsages().length; i++) {
			sec =(double)obj1111.getMemoryUsages()[i];
			avg +=(double)obj1111.getMemoryUsages()[i];
			String secRounded =String.format("%.3f", sec);
			int a = i+1;
			System.out.print(secRounded+ "   ");
			
		}
		//System.out.print("(Time)");
		//System.out.println(obj.getAverageTestTime());
		String memoryAvg1111 =String.format("%.3f", obj1111.getAverageMemoryUsage());
		System.out.println(memoryAvg1111 + " (MEMORY, MEMORY AVG)") ;
		System.out.println();
		
		
		
		
		
		
		
		
		System.out.println("TestType = Push");
		
		
		
		
		
		
		System.out.print("ArrayBasedStack   " );
		
		
		
		
		
		
		 sD.createStack(StackType.ArrayBasedStack,TestType.Pop);
			for(int i=1; i <= 10000;i++ ) {
				stack.pop();
				
			}
			//
			System.out.print("ArrayBasedStack   " );
			arr=sD.runTestCase(StackType.ArrayBasedStack,TestType.Pop, 10);
		 obj = (TestTimes)arr[arr.length-1];
			obj.setTimeUnits(TestTimesInterface.TimeUnits.MicroSeconds);
			for(int i=0; i <obj.getTestTimes().length; i++) {
				sec =(double)obj.getTestTimes()[i];
				avg +=(double)obj.getTestTimes()[i];
				String secRounded =String.format("%.3f", sec);
				//int a = i+1;
				//System.out.print( "Run      " + a);
				
				System.out.print(secRounded + "   ");
			}
			testTimesAvg =String.format("%.3f", obj.getAverageTestTime());
			System.out.println(testTimesAvg + " (TIME, TIME AVG)");
			obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
			for(int i=0; i <obj.getMemoryUsages().length; i++) {
				sec =(double)obj.getMemoryUsages()[i];
				avg +=(double)obj.getMemoryUsages()[i];
				String secRounded =String.format("%.3f", sec);
				int a = i+1;
				System.out.print(secRounded+ "   ");
				
			}
			//System.out.print("(Time)");
			//System.out.println(obj.getAverageTestTime());
			 memoryAvg =String.format("%.3f", obj.getAverageMemoryUsage());
			System.out.println(memoryAvg + " (MEMORY, MEMORY AVG)") ;
			System.out.println();
			
			//System.out.println("TestType = Pop");
			//System.out.println("---------------------------");
		    sD.createStack(StackType.LinkedStack,TestType.Pop);
			for(int i=1; i <= 10000;i++ ) {
				stack.pop();
				
			}
			//
			System.out.print("LinkedStack   " );
			arr=sD.runTestCase(StackType.LinkedStack,TestType.Pop, 10);
			// obj = (TestTimes)arr[arr.length-1];
			obj.setTimeUnits(TestTimesInterface.TimeUnits.MicroSeconds);
			for(int i=0; i <obj.getTestTimes().length; i++) {
				sec =(double)obj.getTestTimes()[i];
				avg +=(double)obj.getTestTimes()[i];
				String secRounded =String.format("%.3f", sec);
				//int a = i+1;
				//System.out.print( "Run      " + a);
				
				System.out.print(secRounded + "   ");
			}
			 testTimesAvg =String.format("%.3f", obj.getAverageTestTime());
			System.out.println(testTimesAvg + " (TIME, TIME AVG)");
			obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
			for(int i=0; i <obj.getMemoryUsages().length; i++) {
				sec =(double)obj.getMemoryUsages()[i];
				avg +=(double)obj.getMemoryUsages()[i];
				String secRounded =String.format("%.3f", sec);
				int a = i+1;
				System.out.print(secRounded+ "   ");
				
			}
			//System.out.println(obj.getAverageTestTime());
			 memoryAvg =String.format("%.3f", obj.getAverageMemoryUsage());
			System.out.println(memoryAvg + " (MEMORY, MEMORY AVG)");
			System.out.println();
			
			
			sD.createStack(StackType.ArrayBasedStack,TestType.Push);
			for(int i=1; i <= 10000;i++ ) {
				stack.push("i");
				
			}
			//
			System.out.print("ArrayBasedStack   " );
			arr=sD.runTestCase(StackType.ArrayBasedStack,TestType.Push, 10);
			obj1 = (TestTimes)arr[arr.length-1];
			obj1.setTimeUnits(TestTimesInterface.TimeUnits.MilliSeconds);
			for(int i=0; i <obj1.getTestTimes().length; i++) {
				sec =(double)obj1.getTestTimes()[i];
				avg +=(double)obj1.getTestTimes()[i];
				String secRounded =String.format("%.3f", sec);
				//int a = i+1;
				//System.out.print( "Run      " + a);
				
				System.out.print(secRounded + "   ");
			}
	 testTimesAvg1 =String.format("%.3f", obj1.getAverageTestTime());
			System.out.println(testTimesAvg1 + " (TIME, TIME AVG)");
			obj1.setMemoryUnits(TestTimesInterface.MemoryUnits.Bytes);
			for(int i=0; i <obj1.getMemoryUsages().length; i++) {
				sec =(double)obj1.getMemoryUsages()[i];
				avg +=(double)obj1.getMemoryUsages()[i];
				String secRounded =String.format("%.3f", sec);
				int a = i+1;
				System.out.print(secRounded+ "   ");
				
			}
			//System.out.print("(Time)");
			//System.out.println(obj.getAverageTestTime());
			 memoryAvg1 =String.format("%.3f", obj1.getAverageMemoryUsage());
			System.out.println(memoryAvg1 + " (MEMORY, MEMORY AVG)") ;
			System.out.println();
			
			
			sD.createStack(StackType.ArrayBasedStack,TestType.Push);
			for(int i=1; i <= 10000;i++ ) {
				stack.push("i");
				
			}
			//
			System.out.print("ArrayBasedStack   " );
			arr=sD.runTestCase(StackType.LinkedStack,TestType.Push, 10);
			 obj11 = (TestTimes)arr[arr.length-1];
			obj11.setTimeUnits(TestTimesInterface.TimeUnits.MilliSeconds);
			for(int i=0; i <obj11.getTestTimes().length; i++) {
				sec =(double)obj11.getTestTimes()[i];
				avg +=(double)obj11.getTestTimes()[i];
				String secRounded =String.format("%.3f", sec);
				//int a = i+1;
				//System.out.print( "Run      " + a);
				
				System.out.print(secRounded + "   ");
			}
			 testTimesAvg11 =String.format("%.3f", obj11.getAverageTestTime());
			System.out.println(testTimesAvg11 + " (TIME, TIME AVG)");
			obj11.setMemoryUnits(TestTimesInterface.MemoryUnits.Bytes);
			for(int i=0; i <obj11.getMemoryUsages().length; i++) {
				sec =(double)obj11.getMemoryUsages()[i];
				avg +=(double)obj11.getMemoryUsages()[i];
				String secRounded =String.format("%.3f", sec);
				int a = i+1;
				System.out.print(secRounded+ "   ");
				
			}
			//System.out.print("(Time)");
			//System.out.println(obj.getAverageTestTime());
			 memoryAvg11 =String.format("%.3f", obj11.getAverageMemoryUsage());
			System.out.println(memoryAvg11 + " (MEMORY, MEMORY AVG)") ;
			System.out.println();
			
			
			
			sD.createStack(StackType.ArrayBasedStack,TestType.Push);
			for(int i=1; i <= 10000;i++ ) {
				stack.push("i" +i);
				
			}
			//
			System.out.print("ArrayBasedStack   " );
			arr=sD.runTestCase(StackType.ArrayBasedStack,TestType.Push, 10);
			 obj111 = (TestTimes)arr[arr.length-1];
			obj111.setTimeUnits(TestTimesInterface.TimeUnits.NanoSeconds);
			for(int i=0; i <obj111.getTestTimes().length; i++) {
				sec =(double)obj111.getTestTimes()[i];
				avg +=(double)obj111.getTestTimes()[i];
				String secRounded =String.format("%.3f", sec);
				//int a = i+1;
				//System.out.print( "Run      " + a);
				
				System.out.print(secRounded + "   ");
			}
			 testTimesAvg111 =String.format("%.3f", obj111.getAverageTestTime());
			System.out.println(testTimesAvg111 + " (TIME, TIME AVG)");
			obj111.setMemoryUnits(TestTimesInterface.MemoryUnits.MegaBytes);
			for(int i=0; i <obj111.getMemoryUsages().length; i++) {
				sec =(double)obj111.getMemoryUsages()[i];
				avg +=(double)obj111.getMemoryUsages()[i];
				String secRounded =String.format("%.3f", sec);
				int a = i+1;
				System.out.print(secRounded+ "   ");
				
			}
			//System.out.print("(Time)");
			//System.out.println(obj.getAverageTestTime());
			 memoryAvg111 =String.format("%.3f", obj111.getAverageMemoryUsage());
			System.out.println(memoryAvg111 + " (MEMORY, MEMORY AVG)") ;
			System.out.println();
			
			
			sD.createStack(StackType.ArrayBasedStack,TestType.Push);
			for(int i=1; i <= 10000;i++ ) {
				stack.pop();
				
			}
			//
			System.out.print("ArrayBasedStack   " );
			arr=sD.runTestCase(StackType.ArrayBasedStack,TestType.Push, 10);
			 obj1111 = (TestTimes)arr[arr.length-1];
			obj1111.setTimeUnits(TestTimesInterface.TimeUnits.Seconds);
			for(int i=0; i <obj1111.getTestTimes().length; i++) {
				sec =(double)obj1111.getTestTimes()[i];
				avg +=(double)obj1111.getTestTimes()[i];
				String secRounded =String.format("%.3f", sec);
				//int a = i+1;
				//System.out.print( "Run      " + a);
				
				System.out.print(secRounded + "   ");
			}
 testTimesAvg1111 =String.format("%.3f", obj1111.getAverageTestTime());
			System.out.println(testTimesAvg1111 + " (TIME, TIME AVG)");
			obj1111.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
			for(int i=0; i <obj1111.getMemoryUsages().length; i++) {
				sec =(double)obj1111.getMemoryUsages()[i];
				avg +=(double)obj1111.getMemoryUsages()[i];
				String secRounded =String.format("%.3f", sec);
				int a = i+1;
				System.out.print(secRounded+ "   ");
				
			}
			//System.out.print("(Time)");
			//System.out.println(obj.getAverageTestTime());
		memoryAvg1111 =String.format("%.3f", obj1111.getAverageMemoryUsage());
			System.out.println(memoryAvg1111 + " (MEMORY, MEMORY AVG)") ;
			System.out.println();
			
		
	}



}