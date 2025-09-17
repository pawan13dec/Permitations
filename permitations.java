class Permitations{
    public static void printper(String str,String permitation) {
        if (str.length()==0){
            System.out.println(permitation);
            return;
        }
        for(int i=0;i<str.length();i++){
            char currchar=str.charAt(i);
            String newstr=str.substring(0,i)+str.substring(i+1);
            printper(newstr,permitation+currchar);
        }
    }
    public static void main(String[] args) {
        String str="abc";
        printper(str,"");
    }
}
