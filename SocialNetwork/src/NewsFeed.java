import java.util.ArrayList;

public class NewsFeed {

    private ArrayList<MessagePost> posts;

    public NewsFeed() {
        posts = new ArrayList<MessagePost>();
    }

    public boolean addPost(MessagePost post) {
        return posts.add(post);
    }

    public String show() {
        String str = "";

        for(MessagePost post : posts) {
            str += post.display() + "\n";
        }

        if (str.isEmpty()){
            return "No Posts";
        }
        else {
            return str;
        }
    }

    public int numberOfPosts(){
        return posts.size();
    }

    public boolean isValidIndex(int index){
        return (index >= 0) && (index < posts.size());
    }

    public MessagePost findMessagePost(int index){
        if (isValidIndex(index)){
            return posts.get(index);
        }
        return null;
    }

    public boolean updateMessagePost(int indexToUpdate, MessagePost updateDetails){
        MessagePost foundMessage = findMessagePost(indexToUpdate);

        if (foundMessage != null) {
            foundMessage.setAuthor(updateDetails.getAuthor());
            foundMessage.setMessage(updateDetails.getMessage());
            return true;
        }
        return false;
    }
}