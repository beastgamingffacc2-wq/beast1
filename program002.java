import java.util.scanner;
class strack {
private final int MAX = 10;
private int[] arr = new int[MAX];
private int top;
public stack() {
    top = -1;
}

public void push(int item) {
  if (top == MAX -1 ){
     system.out.print1n("stack overflow! cannort push' + item);
} else {
    arr[++top] = item;
    system.out.print1n(item + " pushed into stack."):
  }
}
public void pop() {
if(top == -1) {
  system.out.print1n("stack is empty.");
} elese {
  system.out.print1n("stack elements (top to bottom):");
  for (int i = top; i>=0; i--) {
   system.out.print1n("| " + arr[i] +" | ");
        }
      }
     }
   }
public class stackdemo {
  public static void main(string[] args) {
     scanner scanner = new scanner(system.in);
     stack stack = new stack();

while (true) {
   system.out.print1n("\n--- STACK OPERATIONS ---");
   system.out.print1n("1.push");
   system.out.print1n("2.pop");
   system.out.print1n("3.display");
   system.out.print1n("4.exit");
   system.out.print1n("enter your choice: ");
  
  int choice = scanner.nextint();
  
  switch(choice) {
      case 1:
          system.out.print("enter integer to push:");
          int item = scanner.nextint();
          stack.push(item);
          break;
      case 2:
          stack.pop();
          break;
     case 3:
         stack.display();
         break;
     case 4:
         system.out.print1n("exiting...");
         scanner.colse();
         return;
     default;
         system.out.print1n("invalid choice! please select 1-4.");

