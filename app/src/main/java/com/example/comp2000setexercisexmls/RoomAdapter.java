package com.example.comp2000setexercisexmls;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.Holder>{
    interface OnSelect {void select(Room room);}

    private final List<Room> rooms;
    private final OnSelect listener;

    RoomAdapter(List<Room> rooms, OnSelect listener) {
        this.rooms = rooms;
        this.listener = listener;
    }

    static class Holder extends RecyclerView.ViewHolder{
        Holder(View view) { super(view); }
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder (@NonNull ViewGroup parent, int viewType){
        return new Holder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_room, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position){
        Room room = rooms.get(position);
        ((TextView) holder.itemView.findViewById(R.id.tvRoomName)).setText(room.name);
        ((TextView) holder.itemView.findViewById(R.id.tvRoomDetails)).setText(room.capacity + " people · " + room.type);
        holder.itemView.findViewById(R.id.btnSelectRoom).setOnClickListener(v -> listener.select(room));
    }

    @Override
    public int getItemCount(){return rooms.size();}
}
