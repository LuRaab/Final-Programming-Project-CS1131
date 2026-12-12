import java.util.Set;
import java.util.LinkedHashSet;
public class LetStmt extends Stmt

{
private  String variable;
private Expr expression;
public LetStmt(String variable,Expr expression)
{
	this.variable=variable;
	this.expression = expression;


}
public String getVariable()
{
	return variable;
}
public Expr getExpression()
{
	return expression;
}
@Override
public String def()
{
	return variable;
}
@Override
public Set<String> use()
{
Set<String> variables = new LinkedHashSet<>();
expression.collectVars(variables);
return variables;


}
@Override
public String show()
{
return "let " + variable + " = " + expression.show();
}
@Override
public String tree(int depth)

{
		String result = indent( depth ) + "let " + variable + " =\n";
		result += expression.tree( depth + 1 );

		return result;
	
}
@Override
public void run(Machine machine)
{
	int x = 0;
	try{x = Integer.parseInt(expression.show());}
	catch(Exception e){
	 try{x = machine.get(expression.show());}
	 catch(Exception r){x = expression.value(machine);}
	}
	machine.set(variable,x);	
}


}
