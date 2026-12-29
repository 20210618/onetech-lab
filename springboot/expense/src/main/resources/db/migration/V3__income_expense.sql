-- 交易方向：expense=支出，income=收入；历史记录默认按支出处理
alter table expense_transaction
    add column tx_type varchar(10) not null default 'expense';

alter table expense_transaction
    add constraint expense_transaction_tx_type_check check (tx_type in ('expense', 'income'));

-- 去重键纳入收支方向，避免同日期同金额同商户的收支记录互相误判为重复
update expense_transaction
   set dedupe_key = 'expense|' || dedupe_key
 where dedupe_key <> '';

create index idx_tx_user_type_date on expense_transaction (user_id, tx_type, tx_date desc);
