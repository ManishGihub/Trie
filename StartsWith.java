// Create a function boolean startsWith(String prefix) for a trie. returns true if there is 
// previously inserted string word that has the prefix prefix and false otherewise.

public class StartsWith{
  static class Node{
    Node children[];
    boolean eow;

    Node(){
      children = new Node[26];
      for(int i=0;i<26;i++){
        children[i] = null;
      }
      eow = false;
    }
  }

  static Node root = new Node();

  public static void insert(String word){
    Node curr = root;
    for(int i=0;i<word.length();i++){
      int idx = word.charAt(i) - 'a';

      if(curr.children[idx] == null){
        curr.children[idx] = new Node();
      }
      if(i == word.length()-1){
        curr.children[idx].eow = true;
      }
      curr = curr.children[idx];
    }
  }

  public static boolean startsWith(String word){
    Node curr = root;

    for(int i=0;i<word.length();i++){
      int idx = word.charAt(i) - 'a';

      if(curr.children[idx] == null){
        return false;
      }

      curr = curr.children[idx];
    }
    return true;
  }
  public static void main(String args[]){
    String words[] = {"apple","app","man","mango","woman"};

    for(int i=0;i<words.length;i++){
      insert(words[i]);
    }

    System.out.println(startsWith("moon"));
  }
}

// output

// app -> true 
// moon -> false
