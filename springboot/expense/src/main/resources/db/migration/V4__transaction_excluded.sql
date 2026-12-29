-- 是否不计入统计总数：true 表示仅留存记录，不参与统计、预算与合计
alter table expense_transaction
    add column excluded boolean not null default false;
