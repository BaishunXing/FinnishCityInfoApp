package com.example.anew.finland;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.List;


public class BasicAdapter extends RecyclerView.Adapter<BasicAdapter.BasicViewHolder> {

    private List<RecycleBean> recycleBeanList;
    private Context context;

    public BasicAdapter(List<RecycleBean> recycleBeanList, Context context) {
        this.recycleBeanList = recycleBeanList;
        this.context = context;
    }

    @NonNull
    @Override
    public BasicViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = View.inflate(context, R.layout.list_item, null);
        return new BasicViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BasicViewHolder holder, int position) {
        holder.tv.setText(recycleBeanList.get(position).getCity_name());
    }

    @Override
    public int getItemCount() {
        return recycleBeanList == null ? 0: recycleBeanList.size();
    }
    public RecycleBean getItem(int position){
        return recycleBeanList.get(position);
    }
    private OnRecyclerItemClickListener monRecyclerItemClickListener;
    public void setMonRecyclerItemClickListener(OnRecyclerItemClickListener listener){
        monRecyclerItemClickListener = listener;
    }
    public interface  OnRecyclerItemClickListener{
        void OnRecyclerItemClick(int position);
    }
    public class BasicViewHolder extends RecyclerView.ViewHolder {
        private TextView tv;
        public BasicViewHolder(@NonNull View itemView) {
            super(itemView);
            tv = itemView.findViewById(R.id.recycle_item);
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if(monRecyclerItemClickListener != null){
                        monRecyclerItemClickListener.OnRecyclerItemClick(getAdapterPosition());
                    }
                }
            });
        }


    }
}
