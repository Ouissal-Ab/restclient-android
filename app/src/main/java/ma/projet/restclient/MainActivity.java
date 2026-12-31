package ma.projet.restclient;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import ma.projet.restclient.adapter.CompteAdapter;
import ma.projet.restclient.entities.Compte;
import ma.projet.restclient.repository.CompteRepository;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity
        implements CompteAdapter.OnDeleteClickListener, CompteAdapter.OnUpdateClickListener {

    private RecyclerView recyclerView;
    private CompteAdapter adapter;
    private RadioGroup formatGroup;
    private FloatingActionButton addbtn;
    private String currentFormat = "JSON";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        initViews();
        setupRecyclerView();
        setupFormatSelection();
        addbtn.setOnClickListener(v -> showCompteDialog(null));

        loadData();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerView);
        formatGroup = findViewById(R.id.formatGroup);
        addbtn = findViewById(R.id.fabAdd);
    }

    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CompteAdapter(this, this);
        recyclerView.setAdapter(adapter);
    }

    private void setupFormatSelection() {
        formatGroup.setOnCheckedChangeListener((group, checkedId) -> {
            currentFormat = checkedId == R.id.radioJson ? "JSON" : "XML";
            loadData();
        });
    }

    private void loadData() {
        new CompteRepository(currentFormat).getAllCompte(new Callback<List<Compte>>() {
            @Override
            public void onResponse(Call<List<Compte>> call, Response<List<Compte>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.updateData(response.body());
                } else {
                    showToast("Erreur serveur : " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Compte>> call, Throwable t) {
                showToast("Erreur : " + t.getMessage());
            }
        });
    }

    private void showCompteDialog(Compte existant) {
        boolean ajout = existant == null;
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_compte, null);
        EditText etSolde = dialogView.findViewById(R.id.etSolde);
        RadioGroup typeGroup = dialogView.findViewById(R.id.typeGroup);

        if (!ajout) {
            etSolde.setText(String.valueOf(existant.getSolde()));
            typeGroup.check("EPARGNE".equalsIgnoreCase(existant.getType())
                    ? R.id.radioEpargne : R.id.radioCourant);
        }

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(dialogView)
                .setTitle(ajout ? "Ajouter un compte" : "Modifier un compte")
                .setPositiveButton(ajout ? "Ajouter" : "Modifier", null)
                .setNegativeButton("Annuler", null)
                .create();
        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            double solde;
            try {
                solde = Double.parseDouble(etSolde.getText().toString().trim());
            } catch (NumberFormatException e) {
                etSolde.setError("Solde invalide");
                return;
            }
            String type = typeGroup.getCheckedRadioButtonId() == R.id.radioCourant
                    ? "COURANT" : "EPARGNE";

            if (ajout) {
                addCompte(new Compte(null, solde, type, getCurrentDateFormatted()));
            } else {
                updateCompte(new Compte(existant.getId(), solde, type,
                        existant.getDateCreation()));
            }
            dialog.dismiss();
        });
    }

    private String getCurrentDateFormatted() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
    }

    private void addCompte(Compte compte) {
        new CompteRepository("JSON").addCompte(compte,
                resultat("Compte ajouté", "Erreur lors de l'ajout"));
    }

    @Override
    public void onUpdateClick(Compte compte) {
        showCompteDialog(compte);
    }

    private void updateCompte(Compte compte) {
        new CompteRepository("JSON").updateCompte(compte.getId(), compte,
                resultat("Compte modifié", "Erreur lors de la modification"));
    }

    @Override
    public void onDeleteClick(Compte compte) {
        new AlertDialog.Builder(this)
                .setTitle("Confirmation")
                .setMessage("Voulez-vous vraiment supprimer ce compte ?")
                .setPositiveButton("Oui", (dialog, which) -> deleteCompte(compte))
                .setNegativeButton("Non", null)
                .show();
    }

    private void deleteCompte(Compte compte) {
        new CompteRepository("JSON").deleteCompte(compte.getId(),
                resultat("Compte supprimé", "Erreur lors de la suppression"));
    }

    private <T> Callback<T> resultat(String succes, String erreur) {
        return new Callback<T>() {
            @Override
            public void onResponse(Call<T> call, Response<T> response) {
                if (response.isSuccessful()) {
                    showToast(succes);
                    loadData();
                } else {
                    showToast(erreur + " (code " + response.code() + ")");
                }
            }

            @Override
            public void onFailure(Call<T> call, Throwable t) {
                showToast(erreur + " : " + t.getMessage());
            }
        };
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}