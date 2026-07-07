CREATE SCHEMA IF NOT EXISTS qm;
SET search_path = qm, public;

-- table messages
create table messages
(
  message_id bigserial not null,
  priority_code smallint not null,
  email character varying(150),
  sms character varying(20),
  whatsapp character varying(20),
  subject character varying(150) not null,
  message_body text not null,
  instance_id smallint default 0,
  sms_gateway smallint,
  next_run_datetime date,
  created_at timestamp default current_timestamp,
  delivered_at timestamp,
  status_code smallint,
  type_code smallint
);
create index idx_messages_priority_code on messages (priority_code);
create index idx_messages_status_code on messages (status_code);
create index idx_messages_type_code on messages (type_code);
alter table messages add constraint pk_qmessenger_message_id primary key (message_id);
-- message_archives
create table message_archives
(
  message_id bigserial not null,
  priority_code smallint not null,
  email character varying(150),
  sms character varying(20),
  whatsapp character varying(20),
  subject character varying(150) not null,
  message_body text not null,
  instance_id smallint default 0,
  sms_gateway smallint,
  next_run_datetime date,
  created_at timestamp,
  delivered_at timestamp,
  status_code smallint,
  archive_date timestamp default current_timestamp
);
alter table message_archives add constraint pk_message_archives_message_id primary key (message_id);
-- templates
create table templates
(
  template_id serial not null,
  template_subject character varying(150),
  template_body text,
  template_type_code smallint
);
alter table templates add constraint sys_c0033976 primary key (template_id);
