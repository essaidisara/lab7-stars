package com.example.lab7_stars.viewadapter;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.example.lab7_stars.R;
import com.example.lab7_stars.manager.CelebrityManagerESS;
import com.example.lab7_stars.modeles.CelebrityESS;

import java.util.ArrayList;
import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class CelebrityCardAdapterESS extends RecyclerView.Adapter<CelebrityCardAdapterESS.CelebrityViewHolderESS> implements Filterable {

    private Context essContext;
    private List<CelebrityESS> originalCelebrityListESS;
    private List<CelebrityESS> visibleCelebrityListESS;
    private boolean dialogOpenedESS = false;

    public CelebrityCardAdapterESS(Context essContext, List<CelebrityESS> originalCelebrityListESS) {
        this.essContext = essContext;
        this.originalCelebrityListESS = originalCelebrityListESS;
        this.visibleCelebrityListESS = new ArrayList<>(originalCelebrityListESS);
    }

    @NonNull
    @Override
    public CelebrityViewHolderESS onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemViewESS = LayoutInflater.from(essContext).inflate(R.layout.row_celebrity_ess, parent, false);
        return new CelebrityViewHolderESS(itemViewESS);
    }

    @Override
    public void onBindViewHolder(@NonNull CelebrityViewHolderESS holder, int position) {
        CelebrityESS currentCelebrityESS = visibleCelebrityListESS.get(position);

        holder.hiddenIdESS.setText(String.valueOf(currentCelebrityESS.getCelebrityIdESS()));
        holder.nameTextESS.setText(currentCelebrityESS.getCelebrityFullNameESS());
        holder.scoreBarESS.setRating(currentCelebrityESS.getCelebrityScoreESS());

        Glide.with(essContext)
                .load(currentCelebrityESS.getCelebrityImageESS())
                .apply(new RequestOptions().override(220, 220))
                .into(holder.photoESS);

        holder.itemView.setOnClickListener(v -> {
            if (dialogOpenedESS) {
                return;
            }

            int clickedPositionESS = holder.getAdapterPosition();
            if (clickedPositionESS == RecyclerView.NO_POSITION) {
                return;
            }

            dialogOpenedESS = true;

            CelebrityESS selectedCelebrityESS = visibleCelebrityListESS.get(clickedPositionESS);

            View dialogViewESS = LayoutInflater.from(essContext).inflate(R.layout.dialog_rating_ess, null, false);

            CircleImageView dialogImageESS = dialogViewESS.findViewById(R.id.dialogImageESS);
            TextView dialogIdESS = dialogViewESS.findViewById(R.id.dialogIdESS);
            TextView dialogNameESS = dialogViewESS.findViewById(R.id.dialogNameESS);
            RatingBar dialogRatingESS = dialogViewESS.findViewById(R.id.dialogRatingBarESS);

            Glide.with(essContext)
                    .load(selectedCelebrityESS.getCelebrityImageESS())
                    .apply(new RequestOptions().override(180, 180))
                    .into(dialogImageESS);

            dialogIdESS.setText(String.valueOf(selectedCelebrityESS.getCelebrityIdESS()));
            dialogNameESS.setText(selectedCelebrityESS.getCelebrityFullNameESS());
            dialogRatingESS.setRating(selectedCelebrityESS.getCelebrityScoreESS());

            AlertDialog dialogESS = new AlertDialog.Builder(essContext)
                    .setTitle("Modifier la note")
                    .setMessage("Mettre à jour la note de cette personnalité")
                    .setView(dialogViewESS)
                    .setPositiveButton("Enregistrer", (dialog, which) -> {
                        float updatedScoreESS = dialogRatingESS.getRating();
                        selectedCelebrityESS.setCelebrityScoreESS(updatedScoreESS);
                        CelebrityManagerESS.getInstanceESS().updateESS(selectedCelebrityESS);
                        notifyItemChanged(clickedPositionESS);
                        dialogOpenedESS = false;
                    })
                    .setNegativeButton("Fermer", (dialog, which) -> {
                        dialogOpenedESS = false;
                        dialog.dismiss();
                    })
                    .setOnDismissListener(dialog -> dialogOpenedESS = false)
                    .create();

            dialogESS.show();
        });
    }

    @Override
    public int getItemCount() {
        return visibleCelebrityListESS.size();
    }

    @Override
    public Filter getFilter() {
        return celebrityFilterESS;
    }

    private final Filter celebrityFilterESS = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<CelebrityESS> filteredResultsESS = new ArrayList<>();

            if (constraint == null || constraint.length() == 0) {
                filteredResultsESS.addAll(originalCelebrityListESS);
            } else {
                String filterPatternESS = constraint.toString().toLowerCase().trim();

                for (CelebrityESS celebrityESS : originalCelebrityListESS) {
                    if (celebrityESS.getCelebrityFullNameESS().toLowerCase().contains(filterPatternESS)) {
                        filteredResultsESS.add(celebrityESS);
                    }
                }
            }

            FilterResults filterResultsESS = new FilterResults();
            filterResultsESS.values = filteredResultsESS;
            return filterResultsESS;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            visibleCelebrityListESS.clear();
            visibleCelebrityListESS.addAll((List<CelebrityESS>) results.values);
            notifyDataSetChanged();
        }
    };

    public static class CelebrityViewHolderESS extends RecyclerView.ViewHolder {
        TextView hiddenIdESS;
        TextView nameTextESS;
        RatingBar scoreBarESS;
        CircleImageView photoESS;

        public CelebrityViewHolderESS(@NonNull View itemView) {
            super(itemView);
            hiddenIdESS = itemView.findViewById(R.id.hiddenIdESS);
            nameTextESS = itemView.findViewById(R.id.nameTextESS);
            scoreBarESS = itemView.findViewById(R.id.scoreBarESS);
            photoESS = itemView.findViewById(R.id.photoESS);
        }
    }
}