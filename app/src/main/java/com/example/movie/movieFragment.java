package com.example.movie;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;

import android.view.View;

import android.view.ViewGroup;

import android.widget.Button;

import android.widget.EditText;

import android.widget.Toast;

import androidx.annotation.NonNull;

import androidx.annotation.Nullable;

import com.google.firebase.firestore.FirebaseFirestore;



/**
 * A simple {@link Fragment} subclass.
 * Use the {@link movieFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class movieFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public movieFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment movieFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static movieFragment newInstance(String param1, String param2) {
        movieFragment fragment = new movieFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_movie, container, false);
    }
}


class MovieFragment extends Fragment {

    private EditText etMovieName, etReleaseDate, etRunningTime, etSummarize;
    private Button btnSaveMovie;
    private FirebaseFirestore db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_movie, container, false);

        etMovieName = view.findViewById(R.id.etMovieName);
        etReleaseDate = view.findViewById(R.id.etReleaseDate);
        etRunningTime = view.findViewById(R.id.etRunningTime);
        etSummarize = view.findViewById(R.id.etSummarize);
        btnSaveMovie = view.findViewById(R.id.btnSaveMovie);

        db = FirebaseFirestore.getInstance();

        btnSaveMovie.setOnClickListener(v -> saveMovie());

        return view;
    }

    private void saveMovie() {
        String movieName = etMovieName.getText().toString().trim();
        String releaseDate = etReleaseDate.getText().toString().trim();
        String runningTime = etRunningTime.getText().toString().trim();
        String summarize = etSummarize.getText().toString().trim();

        if (movieName.isEmpty() || releaseDate.isEmpty() || runningTime.isEmpty() || summarize.isEmpty()) {
            Toast.makeText(getActivity(), "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Movie movie = new Movie(movieName, releaseDate, runningTime, summarize);

        db.collection("movies")
                .add(movie)
                .addOnSuccessListener(documentReference ->
                        Toast.makeText(getActivity(), "Movie added!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e ->
                        Toast.makeText(getActivity(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}

