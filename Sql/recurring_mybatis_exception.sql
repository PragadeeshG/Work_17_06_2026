create table if not exists recurring_mybatis_exception(
exception_type varchar(255) not null,
executing_app varchar(255) null,
invoked_for varchar(255) null,
all_ds_applicable varchar(255) null,
ds_name varchar(255) null,
ds_screen_id varchar(255) null,
exception_medium varchar(255) null,
mail_status Integer null,
follow_up_required varchar(255) null,
main_event_type varchar(255) null,
entity_state varchar(255) null,
constraint recurring_mybatis_exception_pk primary key(exception_type));