package com.example.lab7_stars.manager;

import com.example.lab7_stars.R;
import com.example.lab7_stars.modeles.CelebrityESS;
import com.example.lab7_stars.repository.IDataAccessESS;

import java.util.ArrayList;
import java.util.List;

public class CelebrityManagerESS implements IDataAccessESS<CelebrityESS> {

    private List<CelebrityESS> celebrityStorageESS;
    private static CelebrityManagerESS instanceESS;

    private CelebrityManagerESS() {
        celebrityStorageESS = new ArrayList<>();
        injectDemoCelebritiesESS();
    }

    public static CelebrityManagerESS getInstanceESS() {
        if (instanceESS == null) {
            instanceESS = new CelebrityManagerESS();
        }
        return instanceESS;
    }

    private void injectDemoCelebritiesESS() {
        celebrityStorageESS.clear();

        celebrityStorageESS.add(new CelebrityESS("Achraf Hakimi", R.drawable.hakimi_ess, 4.9f));
        celebrityStorageESS.add(new CelebrityESS("Yassine Bounou", R.drawable.bounou_ess, 4.8f));
        celebrityStorageESS.add(new CelebrityESS("Sofyan Amrabat", R.drawable.amrabat_ess, 4.7f));
        celebrityStorageESS.add(new CelebrityESS("Hicham El Guerrouj", R.drawable.elguerrouj_ess, 5.0f));
        celebrityStorageESS.add(new CelebrityESS("Soufiane El Bakkali", R.drawable.elbakkali_ess, 4.9f));
        celebrityStorageESS.add(new CelebrityESS("Nawal El Moutawakel", R.drawable.nawal_ess, 4.8f));
        celebrityStorageESS.add(new CelebrityESS("Walid Regragui", R.drawable.walid_regragui_ess, 4.7f));
        celebrityStorageESS.add(new CelebrityESS("Moncef Slaoui", R.drawable.moncef_slaoui_ess, 4.6f));
        celebrityStorageESS.add(new CelebrityESS("Karim Mosta", R.drawable.karim_ess, 4.5f));
        celebrityStorageESS.add(new CelebrityESS("Fatima Ezzahra El Idrissi", R.drawable.fatima_ess, 4.8f));
    }

    @Override
    public boolean createESS(CelebrityESS objectESS) {
        return celebrityStorageESS.add(objectESS);
    }

    @Override
    public boolean updateESS(CelebrityESS objectESS) {
        for (CelebrityESS oneCelebrityESS : celebrityStorageESS) {
            if (oneCelebrityESS.getCelebrityIdESS() == objectESS.getCelebrityIdESS()) {
                oneCelebrityESS.setCelebrityFullNameESS(objectESS.getCelebrityFullNameESS());
                oneCelebrityESS.setCelebrityImageESS(objectESS.getCelebrityImageESS());
                oneCelebrityESS.setCelebrityScoreESS(objectESS.getCelebrityScoreESS());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean deleteESS(CelebrityESS objectESS) {
        return celebrityStorageESS.remove(objectESS);
    }

    @Override
    public CelebrityESS findByIdESS(int idESS) {
        for (CelebrityESS oneCelebrityESS : celebrityStorageESS) {
            if (oneCelebrityESS.getCelebrityIdESS() == idESS) {
                return oneCelebrityESS;
            }
        }
        return null;
    }

    @Override
    public List<CelebrityESS> findAllESS() {
        return celebrityStorageESS;
    }
}