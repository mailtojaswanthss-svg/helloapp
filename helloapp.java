package helloapp;

public class helloapp {
    public static void main(String[] args){
        stringbuilder nameBulider = new stringbuilder("Hello, World!");
        for (int i = 0; i < args.length(); i++){
            nameBulider.append(args[i]);
            if(i < args.length() - 1){
                nameBulider.append(" ,");
            }
            name=nameBulider.toString();
            System.out.println(name);           
             }
        }
    }
}
