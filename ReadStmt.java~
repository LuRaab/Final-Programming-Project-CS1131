import java.util.Set;
import java.util.LinkedHashSet;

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
	machine.set(variable,machine.read());	
}
}
