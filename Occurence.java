package tptyAITS;

class Occurence{

    public static int check(String str,char s,int count){
        if(str.length()==0){
            return count;
        }
        return (str.charAt(0)==s)? check(str.substring(1),s,count+1) :check(str.substring(1),s,count);
    }
    public static void main(String args[]){
        String str="banana";
        char s= 'b';
       System.out.println( check(str,s,0));
    }
}