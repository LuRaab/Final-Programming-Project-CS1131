import java.util.Set;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class ReadStmt extends Stmt {
private String variable;
public ReadStmt(String variable)
{
	this.variable=variable;

}
public String getVariable()
{
	return variable;
	
}
@Override
public String def()
{
return variable;
}
@Override
public Set<String> use() {
      	return new LinkedHashSet<>();
}
@Override
public String show() {
   return "read " + variable;

}
@Override
public String tree(int depth)
{
	return indent(depth)+"read "+variable + "\n";
}
@Override
public void run(Machine machine)
{
	Scanner sc = new Scanner(System.in);
	int readInt = 0;
	boolean pass = false;
	while(!pass){
	pass = true;
	System.out.print(variable + "> ");
	try{
	 readInt = Integer.parseInt(sc.next());
	}
	catch(Exception e){
	 sc.nextLine();
	 System.out.println("INT Expected!");
	 pass = false;
	}
	}
	machine.set(variable,readInt);	
}
}
