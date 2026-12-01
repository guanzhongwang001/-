package text1;
//package:表示当前类在哪个包下
import com.sun.source.tree.Scope;

public class HelloWorld {
    public static void main(String[] args){
        /*
        细节一：
               修改注释颜色
        细节二：
               注释的快捷键
               单行注释快捷键：ctrl+/
               多行注释快捷键：ctrl+shift+/
        细节三：
               注释的运行规则：注释不会影响程序运行的结果
        细节四：
               注释的嵌套：
               不能嵌套！
         */
        System.out.println("你好，创世神！");
    }
}
//单行注释
/* 多行注释
多行注释
多行注释
多行注释*/
/**文档注释
 */

/*
关键字：
关键字全部小写。
class 关键字：定义类的关键字。class后面加类名，如HelloWorld。
{}：表示类的范围，所有的需要的代码都应该写在这个{}中。
*/

//public static void main:表示程序的主入口，程序从主入口开始逐行往下执行
