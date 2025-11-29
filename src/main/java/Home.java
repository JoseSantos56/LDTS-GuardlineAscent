import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Home {
    private List<String> home_options;
    private int select_index;
    public Home() {
        home_options = new ArrayList<>();
        // We can add more if we need
        home_options.add("Start");
        home_options.add("Settings");
        home_options.add("Exit");
        select_index = 0;
    }


    public void draw(TextGraphics graphics) throws IOException {

        // Background colour
        graphics.setBackgroundColor(TextColor.Factory.fromString("#000000"));
        graphics.fill(' ');

        graphics.setBackgroundColor(TextColor.ANSI.BLACK);
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        graphics.putString(42,8,"MENU PRINCIPAL");

        // Set buttons
        for (int i =  0; i < home_options.size(); i++){
            int y = 12 + 3 * i;
            if(i == select_index){
                selected_button(graphics,home_options.get(i),45,y);
            }
            else{
                normal_button(graphics,home_options.get(i),45,y);
            }
        }
    }

    private void selected_button(TextGraphics graphics,String s, int x, int y){
        graphics.setBackgroundColor(TextColor.ANSI.GREEN);
        graphics.setForegroundColor(TextColor.ANSI.BLACK);
        graphics.putString(x,y,s);
    }

    private void normal_button(TextGraphics graphics,String s, int x, int y){
        graphics.setBackgroundColor(TextColor.ANSI.BLACK);
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        graphics.putString(x,y,s);
    }

    public void moveUp(){
        if(select_index == 0){
            select_index = home_options.size() - 1;
        }
        else select_index--;
    }

    public void moveDown(){
        if(select_index == home_options.size() - 1){
            select_index = 0;
        }
        else select_index++;
    }

    public int getSelect_index(){
        return select_index;
    }
}
