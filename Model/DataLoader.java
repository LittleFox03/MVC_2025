package Model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DataLoader {
    private List<String[]> readCsv(String path){
        List<String[]> r = new ArrayList<>();
        try(BufferedReader br=new BufferedReader(new FileReader(path))){
            br.readLine();String l;while((l=br.readLine())!=null){r.add(l.split(","));}
        }catch(IOException e){e.printStackTrace();}return r;
    }
    public List<Category> getCategories(){
        List<Category> c=new ArrayList<>();
        for(String[] r:readCsv("Model/Category.csv")){c.add(new Category(Integer.parseInt(r[0]),r[1]));}return c;
    }
    public List<Project> getProjects(){
        List<Project> p=new ArrayList<>();
        for(String[] r:readCsv("Model/Project.csv")){
            p.add(new Project(r[0],r[1],Double.parseDouble(r[2]),r[3],Double.parseDouble(r[4]),Integer.parseInt(r[5]),Integer.parseInt(r[6])));
        }return p;
    }
    public List<User> getUsers(){
        List<User> u=new ArrayList<>();
        for(String[] r:readCsv("Model/User.csv")){u.add(new User(Integer.parseInt(r[0]),r[1]));}return u;
    }
    public List<Pledge> getPledges(){
        List<Pledge> p=new ArrayList<>();
        for(String[] r:readCsv("Model/Pledge.csv")){
            p.add(new Pledge(Integer.parseInt(r[0]),Double.parseDouble(r[1]),Integer.parseInt(r[2]),r[3]));
        }return p;
    }
    public List<RewardTier> getRewardTiers(){
        List<RewardTier> t=new ArrayList<>();
        for(String[] r:readCsv("Model/RewardTier.csv")){
            t.add(new RewardTier(Integer.parseInt(r[0]),r[1],Double.parseDouble(r[2]),r[3],Integer.parseInt(r[4])));
        }return t;
    }
}