package comp1110.homework.J08;


public class Sentence {
    public Word[] words;
    public static class Word{
        String value;
        Type type;
        public Word(String value, Type type){
            this.value=value;
            this.type=type;
        }
        public static enum Type{
            NOUN, ADJECTIVE, VERB
        }
    }
    public Sentence(int size){
        this.words = new Word[size];
    }
    public  boolean isValid(){
        if(words.length<1){
            return false;
        }
        Word.Type lasttype = null;
        boolean f = true;
        int vn = 0;
        for (int i = 0 ; i < words.length;i++){
             if(f){
                 f=false;
                 lasttype = words[i].type;
                 if(words.length==i+1){
                     if(lasttype!= Word.Type.VERB && lasttype!= Word.Type.NOUN){
                         return false;
                     }
                 }
                 if(lasttype== Word.Type.VERB){
                     vn++;
                 }
             }
             else{
                 if(lasttype== Word.Type.NOUN && words[i].type!= Word.Type.VERB){
                     return false;
                 }if(lasttype== Word.Type.ADJECTIVE && !(words[i].type == Word.Type.ADJECTIVE || words[i].type == Word.Type.NOUN)){
                     return false;
                 }if(words[i].type== Word.Type.VERB && vn!=0){
                     return false;
                 }
                 if(i+1==words.length && !(words[i].type== Word.Type.NOUN || words[i].type == Word.Type.VERB)){
                     return false;
                 }
                 lasttype = words[i].type;
                 if(words[i].type== Word.Type.VERB){
                     vn++;
                 }
             }

        }
        if(vn==0){
            return false;
        }
        return true;
    }

}
