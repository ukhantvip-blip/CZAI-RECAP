package com.czai.recap;

import android.app.*;
import android.os.*;
import android.content.*;
import android.net.Uri;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Effect;
import androidx.media3.transformer.Composition;
import androidx.media3.effect.ScaleAndRotateTransformation;
import androidx.media3.transformer.EditedMediaItem;
import androidx.media3.transformer.Effects;
import androidx.media3.transformer.Transformer;
import androidx.media3.transformer.ExportException;
import androidx.media3.transformer.ExportResult;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends Activity {
    private static final int PICK_VIDEO=41;
    private static final int BG=Color.rgb(8,15,30), CARD=Color.rgb(17,29,50), BLUE=Color.rgb(40,120,255), WHITE=Color.WHITE, MUTED=Color.rgb(165,180,205);
    private final ExecutorService worker=Executors.newSingleThreadExecutor();
    private Uri selectedVideo;
    private TextView videoLabel,status;
    private EditText apiKey;
    private Spinner mirrorMode;
    private Transformer transformer;

    @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(BG);getWindow().setNavigationBarColor(BG);showHome();}
    private int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+.5f);}
    private LinearLayout page(){LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setPadding(dp(20),dp(18),dp(20),dp(20));root.setBackgroundColor(BG);return root;}
    private TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);return t;}
    private void heading(LinearLayout root,String s){TextView t=text(s,22,WHITE);t.setTypeface(null,1);t.setPadding(0,dp(18),0,dp(10));root.addView(t);}
    private void card(LinearLayout root,View v){LinearLayout box=new LinearLayout(this);box.setOrientation(1);box.setPadding(dp(16),dp(14),dp(16),dp(14));box.setBackgroundColor(CARD);box.addView(v);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.bottomMargin=dp(12);root.addView(box,p);}
    private Button button(String s,Runnable r){Button b=new Button(this);b.setText(s);b.setTextColor(WHITE);b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(BLUE));b.setOnClickListener(v->r.run());return b;}
    private void showHome(){LinearLayout root=page();ScrollView scroll=new ScrollView(this);scroll.addView(root);setContentView(scroll);
        LinearLayout brand=new LinearLayout(this);brand.setGravity(Gravity.CENTER_VERTICAL);ImageView logo=new ImageView(this);logo.setImageResource(R.drawable.czai_logo_brand);logo.setScaleType(ImageView.ScaleType.FIT_CENTER);brand.addView(logo,new LinearLayout.LayoutParams(dp(58),dp(58)));LinearLayout labels=new LinearLayout(this);labels.setOrientation(1);TextView name=text("CZAI Recap",25,WHITE);name.setTypeface(null,1);labels.addView(name);labels.addView(text("AI VIDEO RECAP STUDIO  •  VERSION 1.0",10,MUTED));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-2,-2);lp.leftMargin=dp(12);brand.addView(labels,lp);root.addView(brand);
        heading(root,"Workspace");card(root,text("Create, prepare and mirror your recap videos from one clean workspace.",15,MUTED));
        heading(root,"Render tools");videoLabel=text("No video selected",14,MUTED);card(root,videoLabel);root.addView(button("Choose video",()->pickVideo()));mirrorMode=new Spinner(this);String[] mirrorOptions={"Mirror: Off","Mirror: Horizontal","Mirror: Vertical","Mirror: Both (180°)"};ArrayAdapter<String> mirrorAdapter=new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,mirrorOptions);mirrorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);mirrorMode.setAdapter(mirrorAdapter);mirrorMode.setSelection(getPreferences(0).getInt("mirror_mode",0));mirrorMode.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener(){@Override public void onItemSelected(android.widget.AdapterView<?> parent,View view,int position,long id){getPreferences(0).edit().putInt("mirror_mode",position).apply();}@Override public void onNothingSelected(android.widget.AdapterView<?> parent){}});card(root,mirrorMode);root.addView(button("Export video",()->exportVideo()));
        heading(root,"Gemini API");apiKey=new EditText(this);apiKey.setSingleLine(true);apiKey.setTextColor(WHITE);apiKey.setHintTextColor(MUTED);apiKey.setHint("Paste Gemini API key");apiKey.setInputType(129);apiKey.setText(getPreferences(0).getString("gemini_key",""));card(root,apiKey);root.addView(button("Save and test API key",()->testKey()));
        status=text("Ready",13,MUTED);status.setPadding(0,dp(16),0,dp(12));root.addView(status);TextView foot=text("CZAI-RECAP  |  Private local workspace",11,MUTED);foot.setGravity(Gravity.CENTER);root.addView(foot);
    }
    private void pickVideo(){Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.setType("video/*");i.addCategory(Intent.CATEGORY_OPENABLE);startActivityForResult(i,PICK_VIDEO);}
    @Override protected void onActivityResult(int req,int res,Intent data){super.onActivityResult(req,res,data);if(req==PICK_VIDEO&&res==RESULT_OK&&data!=null){selectedVideo=data.getData();try{getContentResolver().takePersistableUriPermission(selectedVideo,Intent.FLAG_GRANT_READ_URI_PERMISSION);}catch(Exception ignored){}videoLabel.setText("Video selected: "+selectedVideo.getLastPathSegment());}}
    private void exportVideo(){if(selectedVideo==null){status.setText("Choose a video first.");return;}try{File dir=new File(getExternalFilesDir(android.os.Environment.DIRECTORY_MOVIES),"CZAI-Recap");if(!dir.exists()&&!dir.mkdirs())throw new Exception("Cannot create output folder");File out=new File(dir,"CZAI_Recap_"+System.currentTimeMillis()+".mp4");int mode=mirrorMode.getSelectedItemPosition();java.util.List<Effect> effects;if(mode==1)effects=Collections.singletonList(new ScaleAndRotateTransformation.Builder().setScale(-1f,1f).build());else if(mode==2)effects=Collections.singletonList(new ScaleAndRotateTransformation.Builder().setScale(1f,-1f).build());else if(mode==3)effects=Collections.singletonList(new ScaleAndRotateTransformation.Builder().setScale(-1f,-1f).build());else effects=Collections.emptyList();EditedMediaItem edited=new EditedMediaItem.Builder(MediaItem.fromUri(selectedVideo)).setEffects(new Effects(Collections.emptyList(),effects)).build();transformer=new Transformer.Builder(this).addListener(new Transformer.Listener(){@Override public void onCompleted(Composition c,ExportResult r){runOnUiThread(()->status.setText("Export complete: "+out.getAbsolutePath()));}@Override public void onError(Composition c,ExportResult r,ExportException e){runOnUiThread(()->status.setText("Export failed: "+e.getErrorCodeName()));}}).build();status.setText("Rendering video…");transformer.start(edited,out.getAbsolutePath());}catch(Exception e){status.setText("Export error: "+e.getMessage());}}
    private void testKey(){String key=apiKey.getText().toString().trim();if(key.isEmpty()){status.setText("Enter Gemini API key.");return;}getPreferences(0).edit().putString("gemini_key",key).apply();status.setText("Checking Gemini API…");worker.execute(()->{HttpURLConnection c=null;String result;try{URL u=new URL("https://generativelanguage.googleapis.com/v1beta/models?key="+java.net.URLEncoder.encode(key,"UTF-8"));c=(HttpURLConnection)u.openConnection();c.setRequestMethod("GET");c.setConnectTimeout(15000);c.setReadTimeout(15000);int code=c.getResponseCode();java.io.InputStream stream=code>=200&&code<300?c.getInputStream():c.getErrorStream();java.io.ByteArrayOutputStream buffer=new java.io.ByteArrayOutputStream();byte[] chunk=new byte[4096];int n;while(stream!=null&&(n=stream.read(chunk))!=-1)buffer.write(chunk,0,n);String body=buffer.toString("UTF-8");if(code>=200&&code<300){org.json.JSONObject json=new org.json.JSONObject(body);int count=json.optJSONArray("models")==null?0:json.optJSONArray("models").length();result="Gemini API verified. "+count+" models available.";}else{String detail=body;try{detail=new org.json.JSONObject(body).optJSONObject("error").optString("message",body);}catch(Exception ignored){}result="Gemini API error (HTTP "+code+"): "+detail;}}catch(Exception e){result="Gemini check failed: "+e.getMessage();}finally{if(c!=null)c.disconnect();}String msg=result;runOnUiThread(()->status.setText(msg));});}
    @Override protected void onDestroy(){if(transformer!=null)transformer.cancel();worker.shutdown();super.onDestroy();}
}