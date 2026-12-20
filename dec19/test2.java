// 2d array 
import java.util.*;
class Test2 
{
public static void main(String[]ar) 
{
int[][]y = new int[3][3];
y[0][0]=10;
y[0][1]=20;
y[0][2]=30;

y[1][0]=40;
y[1][1]=50;
y[1][2]=60;

y[2][0]=70;
y[2][1]=80;
y[2][2]=90;

for(int i=0;i<y.length;i++)
{
for(int j=0;j<y.length;j++)
{
System.out.println(y[i][j]+"\t");
}
System.out.println();
}

}
}