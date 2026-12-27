package com.german.openoposfsrs.dialogFragment;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.ViewModelProvider;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.entity.TemaEntity;
import com.german.openoposfsrs.utils.ViewModelFactory;
import com.german.openoposfsrs.viewModel.ClusterViewModel;

public class TemaDialogFragment extends DialogFragment {
    private static final String ARG_TEMA_ID = "temaId";
    private static final long NEW = Long.MIN_VALUE;

    //Static constructor
    public static TemaDialogFragment newInstance(@Nullable Long temaId) {
        TemaDialogFragment f = new TemaDialogFragment();
        Bundle args = new Bundle();
        args.putLong(ARG_TEMA_ID, temaId == null ? NEW : temaId);
        f.setArguments(args);
        return f;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle state) {
        return inflater.inflate(R.layout.dialog_tema, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle state) {
        super.onViewCreated(view, state);

        ClusterViewModel clusterViewModel = new ViewModelProvider(requireActivity(),
                ViewModelFactory.getViewModelFactoryInstance()).get(ClusterViewModel.class);

        EditText title = view.findViewById(R.id.dialog_tema_title);
        long temaId = requireArguments().getLong(ARG_TEMA_ID);
        TemaEntity editing = temaId == NEW ? null : clusterViewModel.findDraftTema(temaId);

        if (editing != null && state == null) {           // prefill once, not after rotation
            title.setText(editing.getTitle());
        }

        view.findViewById(R.id.dialog_cancel_btn).setOnClickListener(v -> dismiss());

        view.findViewById(R.id.dialog_save_btn).setOnClickListener(v -> {
            String text = title.getText().toString().trim();
            if (text.isEmpty()) {
                title.setError(getString(R.string.title_required));
                return;
            }

            //Create new
            if (editing == null) {
                clusterViewModel.addTema(text);
            } //edit the tema
            else {
                TemaEntity updated = new TemaEntity(editing);
                updated.setTitle(text);
                clusterViewModel.updateTema(updated);
            }
            dismiss();
        });
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog d = getDialog();
        if (d != null && d.getWindow() != null) {
            d.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            d.getWindow().setBackgroundDrawableResource(android.R.color.transparent);   // so rounded background shows
        }
    }
}
