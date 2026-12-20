
package com.example.braimxlaw;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class LegalLibraryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_legal_library);

        setupTopic(R.id.btnDomesticViolence,
                "Domestic Violence & Abuse",
                "Domestic violence can include physical harm, threats, emotional abuse, intimidation and controlling behaviour.\n\n" +
                        "If you are facing abuse:\n" +
                        "• Prioritise your immediate safety.\n" +
                        "• Reach out to someone you trust.\n" +
                        "• Keep records of incidents if it is safe to do so.\n" +
                        "• Seek help from local protection services or a qualified lawyer.\n\n" +
                        "Protection options and procedures depend on your location and circumstances.");

        setupTopic(R.id.btnWomenRights,
                "Women's Rights & Harassment",
                "Women have legal protections against harassment and discrimination.\n\n" +
                        "Important awareness points:\n" +
                        "• Workplace harassment can be reported through the relevant organisational and legal complaint mechanisms.\n" +
                        "• Keep messages, emails and other evidence where safe.\n" +
                        "• You can seek guidance from relevant authorities or a lawyer.\n" +
                        "• You should not be pressured to remain silent about harassment.");

        setupTopic(R.id.btnCybercrime,
                "Cybercrime & Online Abuse",
                "Online abuse may include threats, blackmail, cyberstalking, impersonation and sharing private content without consent.\n\n" +
                        "What you can do:\n" +
                        "• Save screenshots, links and relevant messages.\n" +
                        "• Avoid deleting evidence.\n" +
                        "• Secure your accounts and change compromised passwords.\n" +
                        "• Report serious incidents to the relevant cybercrime authority.\n" +
                        "• Do not send money or more private material in response to blackmail.");

        setupTopic(R.id.btnChildProtection,
                "Child Protection",
                "Children have rights to safety, education, dignity and protection from abuse, exploitation and neglect.\n\n" +
                        "If a child may be at risk:\n" +
                        "• Take the concern seriously.\n" +
                        "• Contact a trusted and responsible adult or child protection service.\n" +
                        "• Avoid confronting a suspected abuser if it could increase danger.\n" +
                        "• In an immediate emergency, contact emergency services.");

        setupTopic(R.id.btnFamilyRights,
                "Marriage & Family Rights",
                "Family law matters can involve marriage registration, consent, maintenance, divorce, khula, guardianship and inheritance.\n\n" +
                        "Remember:\n" +
                        "• Keep copies of relevant legal documents.\n" +
                        "• Understand the terms before signing any document.\n" +
                        "• Seek qualified legal advice before making important decisions.\n" +
                        "• Your specific rights depend on the applicable law and facts of your case.");

        setupTopic(R.id.btnWorkplaceRights,
                "Workplace Rights",
                "Workers have protections relating to harassment, discrimination, wages and workplace conditions.\n\n" +
                        "Helpful steps:\n" +
                        "• Keep employment records and relevant communications.\n" +
                        "• Document incidents with dates and details.\n" +
                        "• Check your organisation's complaint procedure.\n" +
                        "• Seek guidance from the relevant labour or harassment authority when needed.");

        setupTopic(R.id.btnTrafficking,
                "Human Trafficking & Forced Marriage",
                "Human trafficking can involve recruitment, transportation or exploitation through force, fraud or coercion. Forced marriage involves marriage without free and valid consent.\n\n" +
                        "Safety guidance:\n" +
                        "• Do not ignore threats, coercion or exploitation.\n" +
                        "• Contact a trusted person or relevant protection organisation.\n" +
                        "• Keep identity and travel documents safe if possible.\n" +
                        "• Seek professional help if you are being threatened or controlled.");

        setupTopic(R.id.btnEducationRights,
                "Education Rights & Bullying",
                "Education is an important right. Students should be able to learn in an environment free from violence, harassment and discrimination.\n\n" +
                        "If bullying or harassment occurs:\n" +
                        "• Record what happened and when.\n" +
                        "• Tell a trusted teacher, guardian or school authority.\n" +
                        "• Report serious threats or abuse to the appropriate authority.\n" +
                        "• Seek support if the situation affects your safety.");
    }

    private void setupTopic(int buttonId, String title, String information) {
        Button button = findViewById(buttonId);

        if (button != null) {
            button.setOnClickListener(v -> showTopic(title, information));
        }
    }

    private void showTopic(String title, String information) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(information)
                .setPositiveButton("Got it", (dialog, which) -> dialog.dismiss())
                .show();
    }
}
