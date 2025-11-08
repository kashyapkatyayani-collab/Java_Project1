package day10;
//object calling with parameter and return type, also print part is in the maim method, that is why boolean x=obj.check (a,b,c);
//System.out.println(x); used true, false that is why boolean, void check is not used as return is used
public class task2user {

	 boolean check(int a, int b, int c) // instead of void check
	
	{
if (a<b)
{
	return true;
}
else if (b<c)
{
	return true;
}
else 
{
	return false;
}
}
}
