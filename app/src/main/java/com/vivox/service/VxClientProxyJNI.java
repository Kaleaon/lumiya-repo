package com.vivox.service;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
class VxClientProxyJNI {
    public static final native String BUILD_DATE_get();

    public static final native String BUILD_HOST_get();

    public static final native String BUILD_PERSON_get();

    public static final native int ND_E_NO_ERROR_get();

    public static final native String SDK_BRANCH_get();

    public static final native String SDK_VERSION_get();

    public static final native int SUBVERSION_CHANGE_get();

    public static final native String SUBVERSION_DATE_get();

    public static final native int VERSION_BUILD_get();

    public static final native int VERSION_MAJOR_get();

    public static final native int VERSION_MICRO_get();

    public static final native int VERSION_MINOR_get();

    public static final native String VIVOX_BUILD_TYPE_get();

    public static final native int VIVOX_SDK_ACCOUNT_CHANNEL_CREATE_AND_INVITE_OBSOLETE_get();

    public static final native int VIVOX_SDK_EVT_SESSION_PARTICIPANT_LIST_OBSOLETE_get();

    public static final native int VIVOX_SDK_HAS_ACCOUNT_SEND_MSG_get();

    public static final native int VIVOX_SDK_HAS_AUX_DIAGNOSTIC_STATE_get();

    public static final native int VIVOX_SDK_HAS_CLIENT_SIDE_RECORDING_V2_get();

    public static final native int VIVOX_SDK_HAS_CLIENT_SIDE_RECORDING_get();

    public static final native int VIVOX_SDK_HAS_CRASH_REPORTING_get();

    public static final native int VIVOX_SDK_HAS_FRAME_TOTALS_get();

    public static final native int VIVOX_SDK_HAS_GENERIC_APP_NOTIFICATIONS_ONLY_get();

    public static final native int VIVOX_SDK_HAS_GROUP_IM_get();

    public static final native int VIVOX_SDK_HAS_INTEGRATED_PROXY_get();

    public static final native int VIVOX_SDK_HAS_MUTE_SCOPE_get();

    public static final native int VIVOX_SDK_HAS_NETWORK_MESSAGE_get();

    public static final native int VIVOX_SDK_HAS_NO_CHANNEL_FOLDERS_get();

    public static final native int VIVOX_SDK_HAS_NO_SCORE_get();

    public static final native int VIVOX_SDK_HAS_PARTICIPANT_TYPE_get();

    public static final native int VIVOX_SDK_HAS_VOICE_FONTS_get();

    public static final native int VIVOX_SDK_NO_IS_AD_PLAYING_get();

    public static final native int VIVOX_SDK_NO_LEGACY_RECORDING_get();

    public static final native int VIVOX_SDK_SESSION_CHANNEL_GET_PARTICIPANTS_OBSOLETE_get();

    public static final native int VIVOX_SDK_SESSION_CONNECT_OBSOLETE_get();

    public static final native int VIVOX_SDK_SESSION_GET_LOCAL_AUDIO_INFO_OBSOLETE_get();

    public static final native int VIVOX_SDK_SESSION_MEDIA_RINGBACK_OBSOLETE_get();

    public static final native int VIVOX_SDK_SESSION_RENDER_AUDIO_OBSOLETE_get();

    public static final native int VIVOX_V_V2_AUDIO_DATA_MONO_PCMU_8000_COLLAPSED_get();

    public static final native int VIVOX_V_V2_AUDIO_DATA_MONO_PCMU_8000_EXPANDED_get();

    public static final native int VIVOX_V_V2_AUDIO_DATA_MONO_PCMU_get();

    public static final native int VIVOX_V_V2_AUDIO_DATA_MONO_SIREN14_32000_EXPANDED_get();

    public static final native int VIVOX_V_V2_AUDIO_DATA_MONO_SIREN14_32000_get();

    public static final native int VXCLIENT_SWIG_VERSION_get();

    public static final native int VX_E_ACCOUNT_MISCONFIGURED_get();

    public static final native int VX_E_ALREADY_LOGGED_IN_get();

    public static final native int VX_E_ALREADY_LOGGED_OUT_get();

    public static final native int VX_E_BUFSIZE_get();

    public static final native int VX_E_CALL_CREATION_FAILED_get();

    public static final native int VX_E_CAPACITY_EXCEEDED_get();

    public static final native int VX_E_CAPTURE_DEVICE_IN_USE_get();

    public static final native int VX_E_CHANNEL_URI_REQUIRED_get();

    public static final native int VX_E_CROSS_DOMAIN_LOGINS_DISABLED_get();

    public static final native int VX_E_FAILED_TO_CONNECT_TO_SERVER_get();

    public static final native int VX_E_FAILED_TO_CONNECT_TO_VOICE_SERVICE_get();

    public static final native int VX_E_FAILED_TO_SEND_REQUEST_TO_VOICE_SERVICE_get();

    public static final native int VX_E_FAILED_get();

    public static final native int VX_E_FILE_CORRUPT_get();

    public static final native int VX_E_FILE_OPEN_FAILED_get();

    public static final native int VX_E_FILE_WRITE_FAILED_REACHED_MAX_FILESIZE_get();

    public static final native int VX_E_FILE_WRITE_FAILED_get();

    public static final native int VX_E_INSUFFICIENT_PRIVILEGE_get();

    public static final native int VX_E_INVALID_APP_TOKEN_get();

    public static final native int VX_E_INVALID_ARGUMENT_get();

    public static final native int VX_E_INVALID_AUTH_TOKEN_get();

    public static final native int VX_E_INVALID_CAPTURE_DEVICE_FOR_REQUESTED_OPERATION_get();

    public static final native int VX_E_INVALID_CAPTURE_DEVICE_SPECIFIER_get();

    public static final native int VX_E_INVALID_CODEC_TYPE_get();

    public static final native int VX_E_INVALID_CONNECTOR_STATE_get();

    public static final native int VX_E_INVALID_FILE_OPERATION_get();

    public static final native int VX_E_INVALID_MASK_get();

    public static final native int VX_E_INVALID_MEDIA_FORMAT_get();

    public static final native int VX_E_INVALID_RENDER_DEVICE_SPECIFIER_get();

    public static final native int VX_E_INVALID_SDK_HANDLE_get();

    public static final native int VX_E_INVALID_SESSION_STATE_get();

    public static final native int VX_E_INVALID_SUBSCRIPTION_RULE_TYPE_get();

    public static final native int VX_E_INVALID_USERNAME_OR_PASSWORD_get();

    public static final native int VX_E_INVALID_XML_get();

    public static final native int VX_E_LOGIN_FAILED_get();

    public static final native int VX_E_LOOP_MODE_RECORDING_NOT_ENABLED_get();

    public static final native int VX_E_MAXIMUM_NUMBER_OF_CALLS_EXCEEEDED_get();

    public static final native int VX_E_MAX_CONNECTOR_LIMIT_EXCEEDED_get();

    public static final native int VX_E_MAX_HTTP_DATA_RESPONSE_SIZE_EXCEEDED_get();

    public static final native int VX_E_MAX_LOGINS_PER_USER_EXCEEDED_get();

    public static final native int VX_E_MAX_PLAYBACK_SESSIONGROUPS_EXCEEDED_get();

    public static final native int VX_E_MAX_SESSION_LIMIT_EXCEEDED_get();

    public static final native int VX_E_MEDIA_DISCONNECT_NOT_ALLOWED_get();

    public static final native int VX_E_MULTI_CHANNEL_DENIED_get();

    public static final native int VX_E_NOT_IMPL_get();

    public static final native int VX_E_NOT_INITIALIZED_get();

    public static final native int VX_E_NOT_LOGGED_IN_get();

    public static final native int VX_E_NO_CAPTURE_DEVICES_FOUND_get();

    public static final native int VX_E_NO_EXIST_get();

    public static final native int VX_E_NO_MORE_FRAMES_get();

    public static final native int VX_E_NO_RENDER_DEVICES_FOUND_get();

    public static final native int VX_E_NO_SESSION_PORTS_AVAILABLE_get();

    public static final native int VX_E_NO_SUCH_SESSION_get();

    public static final native int VX_E_PRELOGIN_INFO_NOT_RETURNED_get();

    public static final native int VX_E_RECORDING_ALREADY_ACTIVE_get();

    public static final native int VX_E_RECORDING_LOOP_BUFFER_EMPTY_get();

    public static final native int VX_E_RENDER_CONTEXT_DOES_NOT_EXIST_get();

    public static final native int VX_E_RENDER_DEVICE_DOES_NOT_EXIST_get();

    public static final native int VX_E_RENDER_DEVICE_IN_USE_get();

    public static final native int VX_E_RENDER_SOURCE_DOES_NOT_EXIST_get();

    public static final native int VX_E_REQUESTCONTEXT_NOT_FOUND_get();

    public static final native int VX_E_REQUEST_CANCELLED_get();

    public static final native int VX_E_REQUEST_NOT_SUPPORTED_get();

    public static final native int VX_E_REQUEST_TYPE_NOT_SUPPORTED_get();

    public static final native int VX_E_RTP_TIMEOUT_get();

    public static final native int VX_E_SESSIONGROUP_NOT_FOUND_get();

    public static final native int VX_E_SESSIONGROUP_TRANSMIT_NOT_ALLOWED_get();

    public static final native int VX_E_SESSION_CHANNEL_TEXT_DENIED_get();

    public static final native int VX_E_SESSION_CREATE_PENDING_get();

    public static final native int VX_E_SESSION_DOES_NOT_HAVE_AUDIO_get();

    public static final native int VX_E_SESSION_DOES_NOT_HAVE_TEXT_get();

    public static final native int VX_E_SESSION_IS_NOT_3D_get();

    public static final native int VX_E_SESSION_MAX_get();

    public static final native int VX_E_SESSION_MEDIA_CONNECT_FAILED_get();

    public static final native int VX_E_SESSION_MEDIA_DISCONNECT_FAILED_get();

    public static final native int VX_E_SESSION_MESSAGE_BUILD_FAILED_get();

    public static final native int VX_E_SESSION_MSG_CONTENT_TYPE_FAILED_get();

    public static final native int VX_E_SESSION_MUST_HAVE_MEDIA_get();

    public static final native int VX_E_SESSION_TERMINATE_PENDING_get();

    public static final native int VX_E_SESSION_TEXT_DENIED_get();

    public static final native int VX_E_SESSION_TEXT_DISABLED_get();

    public static final native int VX_E_STREAM_READ_FAILED_get();

    public static final native int VX_E_SUBSCRIPTION_NOT_FOUND_get();

    public static final native int VX_E_TERMINATESESSION_NOT_VALID_get();

    public static final native int VX_E_TEXT_CONNECT_NOT_ALLOWED_get();

    public static final native int VX_E_TEXT_DISABLED_get();

    public static final native int VX_E_TEXT_DISCONNECT_NOT_ALLOWED_get();

    public static final native int VX_E_UNABLE_TO_OPEN_CAPTURE_DEVICE_get();

    public static final native int VX_E_UNEXPECTED_END_OF_FILE_get();

    public static final native int VX_E_VOICE_FONT_NOT_FOUND_get();

    public static final native int VX_E_WRONG_CONNECTOR_get();

    public static final native int VX_MEDIA_FLAGS_AUDIO_get();

    public static final native int VX_MEDIA_FLAGS_TEXT_get();

    public static final native int VX_RECORDING_FRAME_TYPE_CONTROL_get();

    public static final native int VX_RECORDING_FRAME_TYPE_DELTA_get();

    public static final native int VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_MAX_get();

    public static final native int VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_MIN_get();

    public static final native int VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_RESTART_get();

    public static final native int VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_START_get();

    public static final native int VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_STOP_get();

    public static final native int VX_SESSIONGROUP_PLAYBACK_CONTROL_PAUSE_get();

    public static final native int VX_SESSIONGROUP_PLAYBACK_CONTROL_START_get();

    public static final native int VX_SESSIONGROUP_PLAYBACK_CONTROL_STOP_get();

    public static final native int VX_SESSIONGROUP_PLAYBACK_CONTROL_UNPAUSE_get();

    public static final native int VX_SESSIONGROUP_PLAYBACK_MODE_NORMAL_get();

    public static final native int VX_SESSIONGROUP_PLAYBACK_MODE_VOX_get();

    public static final native int VX_SESSIONGROUP_RECORDING_CONTROL_FLUSH_TO_FILE_get();

    public static final native int VX_SESSIONGROUP_RECORDING_CONTROL_START_get();

    public static final native int VX_SESSIONGROUP_RECORDING_CONTROL_STOP_get();

    public static final native int aux_audio_properties_none_get();

    public static final native int aux_buffer_audio_capture_get();

    public static final native int aux_buffer_audio_render_get();

    public static final native int buddy_presence_away_get();

    public static final native int buddy_presence_brb_get();

    public static final native int buddy_presence_busy_get();

    public static final native int buddy_presence_closed_get();

    public static final native int buddy_presence_custom_get();

    public static final native int buddy_presence_offline_get();

    public static final native int buddy_presence_online_get();

    public static final native int buddy_presence_online_slc_get();

    public static final native int buddy_presence_onthephone_get();

    public static final native int buddy_presence_outtolunch_get();

    public static final native int buddy_presence_pending_get();

    public static final native int buddy_presence_unknown_get();

    public static final native int change_type_delete_get();

    public static final native int change_type_set_get();

    public static final native int channel_mode_auditorium_get();

    public static final native int channel_mode_lecture_get();

    public static final native int channel_mode_none_get();

    public static final native int channel_mode_normal_get();

    public static final native int channel_mode_open_get();

    public static final native int channel_mode_presentation_get();

    public static final native int channel_moderation_type_all_get();

    public static final native int channel_moderation_type_current_user_get();

    public static final native int channel_search_type_all_get();

    public static final native int channel_search_type_non_positional_get();

    public static final native int channel_search_type_positional_get();

    public static final native int channel_type_normal_get();

    public static final native int channel_type_positional_get();

    public static final native int channel_unlock_get();

    public static final native void clear_stats();

    public static final native int connector_mode_normal_get();

    public static final native void delete_vx_account_t(long j);

    public static final native void delete_vx_auto_accept_rule_t(long j);

    public static final native void delete_vx_block_rule_t(long j);

    public static final native void delete_vx_buddy_t(long j);

    public static final native void delete_vx_channel_favorite_group_t(long j);

    public static final native void delete_vx_channel_favorite_t(long j);

    public static final native void delete_vx_channel_t(long j);

    public static final native void delete_vx_device_t(long j);

    public static final native void delete_vx_group_t(long j);

    public static final native void delete_vx_participant_t(long j);

    public static final native void delete_vx_recording_frame_t(long j);

    public static final native void delete_vx_voice_font_t(long j);

    public static final native void destroy_evt(long j, vx_evt_base_t vx_evt_base_tVar);

    public static final native void destroy_message(long j, vx_message_base_t vx_message_base_tVar);

    public static final native void destroy_req(long j, vx_req_base_t vx_req_base_tVar);

    public static final native void destroy_resp(long j, vx_resp_base_t vx_resp_base_tVar);

    public static final native int diagnostic_dump_level_all_get();

    public static final native int dtmf_0_get();

    public static final native int dtmf_1_get();

    public static final native int dtmf_2_get();

    public static final native int dtmf_3_get();

    public static final native int dtmf_4_get();

    public static final native int dtmf_5_get();

    public static final native int dtmf_6_get();

    public static final native int dtmf_7_get();

    public static final native int dtmf_8_get();

    public static final native int dtmf_9_get();

    public static final native int dtmf_A_get();

    public static final native int dtmf_B_get();

    public static final native int dtmf_C_get();

    public static final native int dtmf_D_get();

    public static final native int dtmf_max_get();

    public static final native int dtmf_pound_get();

    public static final native int dtmf_star_get();

    public static final native int evt_account_login_state_change_get();

    public static final native int evt_aux_audio_properties_get();

    public static final native int evt_buddy_and_group_list_changed_get();

    public static final native int evt_buddy_changed_get();

    public static final native int evt_buddy_group_changed_get();

    public static final native int evt_buddy_presence_get();

    public static final native int evt_idle_state_changed_get();

    public static final native int evt_keyboard_mouse_get();

    public static final native int evt_max_get();

    public static final native int evt_media_completion_get();

    public static final native int evt_media_stream_updated_get();

    public static final native int evt_message_get();

    public static final native int evt_network_message_get();

    public static final native int evt_none_get();

    public static final native int evt_participant_added_get();

    public static final native int evt_participant_removed_get();

    public static final native int evt_participant_updated_get();

    public static final native int evt_server_app_data_get();

    public static final native int evt_session_added_get();

    public static final native int evt_session_notification_get();

    public static final native int evt_session_removed_get();

    public static final native int evt_session_updated_get();

    public static final native int evt_sessiongroup_added_get();

    public static final native int evt_sessiongroup_playback_frame_played_get();

    public static final native int evt_sessiongroup_removed_get();

    public static final native int evt_sessiongroup_updated_get();

    public static final native int evt_subscription_get();

    public static final native int evt_text_stream_updated_get();

    public static final native int evt_user_app_data_get();

    public static final native int evt_voice_service_connection_state_changed_get();

    public static final native void free_sdk_string(long j);

    public static final native String get_java_system_property(String str);

    public static final native long get_next_message(int i);

    public static final native long get_next_message_no_wait();

    public static final native long get_stats();

    public static final native int log_error_get();

    public static final native int log_to_none_get();

    public static final native int login_state_error_get();

    public static final native int login_state_logged_in_get();

    public static final native int login_state_logged_out_get();

    public static final native int login_state_logging_in_get();

    public static final native int login_state_logging_out_get();

    public static final native int login_state_resetting_get();

    public static final native int media_codec_type_nm_get();

    public static final native int media_codec_type_none_get();

    public static final native int media_codec_type_pcmu_get();

    public static final native int media_codec_type_siren14_get();

    public static final native int media_codec_type_speex_get();

    public static final native int media_completion_type_none_get();

    public static final native int media_ringback_busy_get();

    public static final native int media_ringback_none_get();

    public static final native int media_ringback_ringing_get();

    public static final native int media_type_none_get();

    public static final native int message_none_get();

    public static final native long message_to_xml(long j, vx_message_base_t vx_message_base_tVar);

    public static final native int mode_auto_accept_get();

    public static final native int mode_auto_add_get();

    public static final native int mode_auto_answer_get();

    public static final native int mode_busy_answer_get();

    public static final native int mode_none_get();

    public static final native int mode_verify_answer_get();

    public static final native int msg_evt_subtype(long j, vx_message_base_t vx_message_base_tVar);

    public static final native int msg_none_get();

    public static final native int msg_req_subtype(long j, vx_message_base_t vx_message_base_tVar);

    public static final native int msg_request_get();

    public static final native int msg_resp_subtype(long j, vx_message_base_t vx_message_base_tVar);

    public static final native int mute_scope_all_get();

    public static final native int mute_scope_audio_get();

    public static final native int mute_scope_text_get();

    public static final native long name_value_pairs_create(int i);

    public static final native long new_vx_account_t();

    public static final native long new_vx_auto_accept_rule_t();

    public static final native long new_vx_block_rule_t();

    public static final native long new_vx_buddy_t();

    public static final native long new_vx_channel_favorite_group_t();

    public static final native long new_vx_channel_favorite_t();

    public static final native long new_vx_channel_t();

    public static final native long new_vx_connectivity_test_result_t();

    public static final native long new_vx_device_t();

    public static final native long new_vx_evt_account_login_state_change_t();

    public static final native long new_vx_evt_aux_audio_properties_t();

    public static final native long new_vx_evt_base_t();

    public static final native long new_vx_evt_buddy_and_group_list_changed_t();

    public static final native long new_vx_evt_buddy_changed_t();

    public static final native long new_vx_evt_buddy_group_changed_t();

    public static final native long new_vx_evt_buddy_presence_t();

    public static final native long new_vx_evt_idle_state_changed_t();

    public static final native long new_vx_evt_keyboard_mouse_t();

    public static final native long new_vx_evt_media_completion_t();

    public static final native long new_vx_evt_media_stream_updated_t();

    public static final native long new_vx_evt_message_t();

    public static final native long new_vx_evt_network_message_t();

    public static final native long new_vx_evt_participant_added_t();

    public static final native long new_vx_evt_participant_removed_t();

    public static final native long new_vx_evt_participant_updated_t();

    public static final native long new_vx_evt_server_app_data_t();

    public static final native long new_vx_evt_session_added_t();

    public static final native long new_vx_evt_session_notification_t();

    public static final native long new_vx_evt_session_removed_t();

    public static final native long new_vx_evt_session_updated_t();

    public static final native long new_vx_evt_sessiongroup_added_t();

    public static final native long new_vx_evt_sessiongroup_playback_frame_played_t();

    public static final native long new_vx_evt_sessiongroup_removed_t();

    public static final native long new_vx_evt_sessiongroup_updated_t();

    public static final native long new_vx_evt_subscription_t();

    public static final native long new_vx_evt_text_stream_updated_t();

    public static final native long new_vx_evt_user_app_data_t();

    public static final native long new_vx_evt_voice_service_connection_state_changed_t();

    public static final native long new_vx_generic_credentials();

    public static final native long new_vx_group_t();

    public static final native long new_vx_message_base_t();

    public static final native long new_vx_name_value_pair_t();

    public static final native long new_vx_participant_t();

    public static final native long new_vx_recording_frame_t();

    public static final native long new_vx_req_account_anonymous_login_t();

    public static final native long new_vx_req_account_authtoken_login_t();

    public static final native long new_vx_req_account_buddy_delete_t();

    public static final native long new_vx_req_account_buddy_search_t();

    public static final native long new_vx_req_account_buddy_set_t();

    public static final native long new_vx_req_account_buddygroup_delete_t();

    public static final native long new_vx_req_account_buddygroup_set_t();

    public static final native long new_vx_req_account_channel_add_acl_t();

    public static final native long new_vx_req_account_channel_add_moderator_t();

    public static final native long new_vx_req_account_channel_change_owner_t();

    public static final native long new_vx_req_account_channel_create_t();

    public static final native long new_vx_req_account_channel_delete_t();

    public static final native long new_vx_req_account_channel_favorite_delete_t();

    public static final native long new_vx_req_account_channel_favorite_group_delete_t();

    public static final native long new_vx_req_account_channel_favorite_group_set_t();

    public static final native long new_vx_req_account_channel_favorite_set_t();

    public static final native long new_vx_req_account_channel_favorites_get_list_t();

    public static final native long new_vx_req_account_channel_get_acl_t();

    public static final native long new_vx_req_account_channel_get_info_t();

    public static final native long new_vx_req_account_channel_get_moderators_t();

    public static final native long new_vx_req_account_channel_get_participants_t();

    public static final native long new_vx_req_account_channel_remove_acl_t();

    public static final native long new_vx_req_account_channel_remove_moderator_t();

    public static final native long new_vx_req_account_channel_search_t();

    public static final native long new_vx_req_account_channel_update_t();

    public static final native long new_vx_req_account_create_auto_accept_rule_t();

    public static final native long new_vx_req_account_create_block_rule_t();

    public static final native long new_vx_req_account_delete_auto_accept_rule_t();

    public static final native long new_vx_req_account_delete_block_rule_t();

    public static final native long new_vx_req_account_get_account_t();

    public static final native long new_vx_req_account_get_session_fonts_t();

    public static final native long new_vx_req_account_get_template_fonts_t();

    public static final native long new_vx_req_account_list_auto_accept_rules_t();

    public static final native long new_vx_req_account_list_block_rules_t();

    public static final native long new_vx_req_account_list_buddies_and_groups_t();

    public static final native long new_vx_req_account_login_t();

    public static final native long new_vx_req_account_logout_t();

    public static final native long new_vx_req_account_post_crash_dump_t();

    public static final native long new_vx_req_account_send_message_t();

    public static final native long new_vx_req_account_send_sms_t();

    public static final native long new_vx_req_account_send_subscription_reply_t();

    public static final native long new_vx_req_account_send_user_app_data_t();

    public static final native long new_vx_req_account_set_login_properties_t();

    public static final native long new_vx_req_account_set_presence_t();

    public static final native long new_vx_req_account_update_account_t();

    public static final native long new_vx_req_account_web_call_t();

    public static final native long new_vx_req_aux_capture_audio_start_t();

    public static final native long new_vx_req_aux_capture_audio_stop_t();

    public static final native long new_vx_req_aux_connectivity_info_t();

    public static final native long new_vx_req_aux_create_account_t();

    public static final native long new_vx_req_aux_deactivate_account_t();

    public static final native long new_vx_req_aux_diagnostic_state_dump_t();

    public static final native long new_vx_req_aux_get_capture_devices_t();

    public static final native long new_vx_req_aux_get_mic_level_t();

    public static final native long new_vx_req_aux_get_render_devices_t();

    public static final native long new_vx_req_aux_get_speaker_level_t();

    public static final native long new_vx_req_aux_get_vad_properties_t();

    public static final native long new_vx_req_aux_global_monitor_keyboard_mouse_t();

    public static final native long new_vx_req_aux_notify_application_state_change_t();

    public static final native long new_vx_req_aux_play_audio_buffer_t();

    public static final native long new_vx_req_aux_reactivate_account_t();

    public static final native long new_vx_req_aux_render_audio_modify_t();

    public static final native long new_vx_req_aux_render_audio_start_t();

    public static final native long new_vx_req_aux_render_audio_stop_t();

    public static final native long new_vx_req_aux_reset_password_t();

    public static final native long new_vx_req_aux_set_capture_device_t();

    public static final native long new_vx_req_aux_set_idle_timeout_t();

    public static final native long new_vx_req_aux_set_mic_level_t();

    public static final native long new_vx_req_aux_set_render_device_t();

    public static final native long new_vx_req_aux_set_speaker_level_t();

    public static final native long new_vx_req_aux_set_vad_properties_t();

    public static final native long new_vx_req_aux_start_buffer_capture_t();

    public static final native long new_vx_req_base_t();

    public static final native long new_vx_req_channel_ban_user_t();

    public static final native long new_vx_req_channel_get_banned_users_t();

    public static final native long new_vx_req_channel_kick_user_t();

    public static final native long new_vx_req_channel_mute_all_users_t();

    public static final native long new_vx_req_channel_mute_user_t();

    public static final native long new_vx_req_channel_set_lock_mode_t();

    public static final native long new_vx_req_connector_create_t();

    public static final native long new_vx_req_connector_get_local_audio_info_t();

    public static final native long new_vx_req_connector_initiate_shutdown_t();

    public static final native long new_vx_req_connector_mute_local_mic_t();

    public static final native long new_vx_req_connector_mute_local_speaker_t();

    public static final native long new_vx_req_connector_set_local_mic_volume_t();

    public static final native long new_vx_req_connector_set_local_speaker_volume_t();

    public static final native long new_vx_req_session_channel_invite_user_t();

    public static final native long new_vx_req_session_create_t();

    public static final native long new_vx_req_session_media_connect_t();

    public static final native long new_vx_req_session_media_disconnect_t();

    public static final native long new_vx_req_session_mute_local_speaker_t();

    public static final native long new_vx_req_session_send_dtmf_t();

    public static final native long new_vx_req_session_send_message_t();

    public static final native long new_vx_req_session_send_notification_t();

    public static final native long new_vx_req_session_set_3d_position_t();

    public static final native long new_vx_req_session_set_local_speaker_volume_t();

    public static final native long new_vx_req_session_set_participant_mute_for_me_t();

    public static final native long new_vx_req_session_set_participant_volume_for_me_t();

    public static final native long new_vx_req_session_set_voice_font_t();

    public static final native long new_vx_req_session_terminate_t();

    public static final native long new_vx_req_session_text_connect_t();

    public static final native long new_vx_req_session_text_disconnect_t();

    public static final native long new_vx_req_sessiongroup_add_session_t();

    public static final native long new_vx_req_sessiongroup_control_audio_injection_t();

    public static final native long new_vx_req_sessiongroup_control_playback_t();

    public static final native long new_vx_req_sessiongroup_control_recording_t();

    public static final native long new_vx_req_sessiongroup_create_t();

    public static final native long new_vx_req_sessiongroup_get_stats_t();

    public static final native long new_vx_req_sessiongroup_remove_session_t();

    public static final native long new_vx_req_sessiongroup_reset_focus_t();

    public static final native long new_vx_req_sessiongroup_set_focus_t();

    public static final native long new_vx_req_sessiongroup_set_playback_options_t();

    public static final native long new_vx_req_sessiongroup_set_session_3d_position_t();

    public static final native long new_vx_req_sessiongroup_set_tx_all_sessions_t();

    public static final native long new_vx_req_sessiongroup_set_tx_no_session_t();

    public static final native long new_vx_req_sessiongroup_set_tx_session_t();

    public static final native long new_vx_req_sessiongroup_terminate_t();

    public static final native long new_vx_req_sessiongroup_unset_focus_t();

    public static final native long new_vx_resp_account_anonymous_login_t();

    public static final native long new_vx_resp_account_authtoken_login_t();

    public static final native long new_vx_resp_account_buddy_delete_t();

    public static final native long new_vx_resp_account_buddy_search_t();

    public static final native long new_vx_resp_account_buddy_set_t();

    public static final native long new_vx_resp_account_buddygroup_delete_t();

    public static final native long new_vx_resp_account_buddygroup_set_t();

    public static final native long new_vx_resp_account_channel_add_acl_t();

    public static final native long new_vx_resp_account_channel_add_moderator_t();

    public static final native long new_vx_resp_account_channel_change_owner_t();

    public static final native long new_vx_resp_account_channel_create_t();

    public static final native long new_vx_resp_account_channel_delete_t();

    public static final native long new_vx_resp_account_channel_favorite_delete_t();

    public static final native long new_vx_resp_account_channel_favorite_group_delete_t();

    public static final native long new_vx_resp_account_channel_favorite_group_set_t();

    public static final native long new_vx_resp_account_channel_favorite_set_t();

    public static final native long new_vx_resp_account_channel_favorites_get_list_t();

    public static final native long new_vx_resp_account_channel_get_acl_t();

    public static final native long new_vx_resp_account_channel_get_info_t();

    public static final native long new_vx_resp_account_channel_get_moderators_t();

    public static final native long new_vx_resp_account_channel_get_participants_t();

    public static final native long new_vx_resp_account_channel_remove_acl_t();

    public static final native long new_vx_resp_account_channel_remove_moderator_t();

    public static final native long new_vx_resp_account_channel_search_t();

    public static final native long new_vx_resp_account_channel_update_t();

    public static final native long new_vx_resp_account_create_auto_accept_rule_t();

    public static final native long new_vx_resp_account_create_block_rule_t();

    public static final native long new_vx_resp_account_delete_auto_accept_rule_t();

    public static final native long new_vx_resp_account_delete_block_rule_t();

    public static final native long new_vx_resp_account_get_account_t();

    public static final native long new_vx_resp_account_get_session_fonts_t();

    public static final native long new_vx_resp_account_get_template_fonts_t();

    public static final native long new_vx_resp_account_list_auto_accept_rules_t();

    public static final native long new_vx_resp_account_list_block_rules_t();

    public static final native long new_vx_resp_account_list_buddies_and_groups_t();

    public static final native long new_vx_resp_account_login_t();

    public static final native long new_vx_resp_account_logout_t();

    public static final native long new_vx_resp_account_post_crash_dump_t();

    public static final native long new_vx_resp_account_send_message_t();

    public static final native long new_vx_resp_account_send_sms_t();

    public static final native long new_vx_resp_account_send_subscription_reply_t();

    public static final native long new_vx_resp_account_send_user_app_data_t();

    public static final native long new_vx_resp_account_set_login_properties_t();

    public static final native long new_vx_resp_account_set_presence_t();

    public static final native long new_vx_resp_account_update_account_t();

    public static final native long new_vx_resp_account_web_call_t();

    public static final native long new_vx_resp_aux_capture_audio_start_t();

    public static final native long new_vx_resp_aux_capture_audio_stop_t();

    public static final native long new_vx_resp_aux_connectivity_info_t();

    public static final native long new_vx_resp_aux_create_account_t();

    public static final native long new_vx_resp_aux_deactivate_account_t();

    public static final native long new_vx_resp_aux_diagnostic_state_dump_t();

    public static final native long new_vx_resp_aux_get_capture_devices_t();

    public static final native long new_vx_resp_aux_get_mic_level_t();

    public static final native long new_vx_resp_aux_get_render_devices_t();

    public static final native long new_vx_resp_aux_get_speaker_level_t();

    public static final native long new_vx_resp_aux_get_vad_properties_t();

    public static final native long new_vx_resp_aux_global_monitor_keyboard_mouse_t();

    public static final native long new_vx_resp_aux_notify_application_state_change_t();

    public static final native long new_vx_resp_aux_play_audio_buffer_t();

    public static final native long new_vx_resp_aux_reactivate_account_t();

    public static final native long new_vx_resp_aux_render_audio_modify_t();

    public static final native long new_vx_resp_aux_render_audio_start_t();

    public static final native long new_vx_resp_aux_render_audio_stop_t();

    public static final native long new_vx_resp_aux_reset_password_t();

    public static final native long new_vx_resp_aux_set_capture_device_t();

    public static final native long new_vx_resp_aux_set_idle_timeout_t();

    public static final native long new_vx_resp_aux_set_mic_level_t();

    public static final native long new_vx_resp_aux_set_render_device_t();

    public static final native long new_vx_resp_aux_set_speaker_level_t();

    public static final native long new_vx_resp_aux_set_vad_properties_t();

    public static final native long new_vx_resp_aux_start_buffer_capture_t();

    public static final native long new_vx_resp_base_t();

    public static final native long new_vx_resp_channel_ban_user_t();

    public static final native long new_vx_resp_channel_get_banned_users_t();

    public static final native long new_vx_resp_channel_kick_user_t();

    public static final native long new_vx_resp_channel_mute_all_users_t();

    public static final native long new_vx_resp_channel_mute_user_t();

    public static final native long new_vx_resp_channel_set_lock_mode_t();

    public static final native long new_vx_resp_connector_create_t();

    public static final native long new_vx_resp_connector_get_local_audio_info_t();

    public static final native long new_vx_resp_connector_initiate_shutdown_t();

    public static final native long new_vx_resp_connector_mute_local_mic_t();

    public static final native long new_vx_resp_connector_mute_local_speaker_t();

    public static final native long new_vx_resp_connector_set_local_mic_volume_t();

    public static final native long new_vx_resp_connector_set_local_speaker_volume_t();

    public static final native long new_vx_resp_session_channel_invite_user_t();

    public static final native long new_vx_resp_session_create_t();

    public static final native long new_vx_resp_session_media_connect_t();

    public static final native long new_vx_resp_session_media_disconnect_t();

    public static final native long new_vx_resp_session_mute_local_speaker_t();

    public static final native long new_vx_resp_session_send_dtmf_t();

    public static final native long new_vx_resp_session_send_message_t();

    public static final native long new_vx_resp_session_send_notification_t();

    public static final native long new_vx_resp_session_set_3d_position_t();

    public static final native long new_vx_resp_session_set_local_speaker_volume_t();

    public static final native long new_vx_resp_session_set_participant_mute_for_me_t();

    public static final native long new_vx_resp_session_set_participant_volume_for_me_t();

    public static final native long new_vx_resp_session_set_voice_font_t();

    public static final native long new_vx_resp_session_terminate_t();

    public static final native long new_vx_resp_session_text_connect_t();

    public static final native long new_vx_resp_session_text_disconnect_t();

    public static final native long new_vx_resp_sessiongroup_add_session_t();

    public static final native long new_vx_resp_sessiongroup_control_audio_injection_t();

    public static final native long new_vx_resp_sessiongroup_control_playback_t();

    public static final native long new_vx_resp_sessiongroup_control_recording_t();

    public static final native long new_vx_resp_sessiongroup_create_t();

    public static final native long new_vx_resp_sessiongroup_get_stats_t();

    public static final native long new_vx_resp_sessiongroup_remove_session_t();

    public static final native long new_vx_resp_sessiongroup_reset_focus_t();

    public static final native long new_vx_resp_sessiongroup_set_focus_t();

    public static final native long new_vx_resp_sessiongroup_set_playback_options_t();

    public static final native long new_vx_resp_sessiongroup_set_session_3d_position_t();

    public static final native long new_vx_resp_sessiongroup_set_tx_all_sessions_t();

    public static final native long new_vx_resp_sessiongroup_set_tx_no_session_t();

    public static final native long new_vx_resp_sessiongroup_set_tx_session_t();

    public static final native long new_vx_resp_sessiongroup_terminate_t();

    public static final native long new_vx_resp_sessiongroup_unset_focus_t();

    public static final native long new_vx_sdk_config_t();

    public static final native long new_vx_stat_sample_t();

    public static final native long new_vx_stat_thread_t();

    public static final native long new_vx_state_account_t();

    public static final native long new_vx_state_buddy_contact_t();

    public static final native long new_vx_state_buddy_group_t();

    public static final native long new_vx_state_buddy_t();

    public static final native long new_vx_state_connector_t();

    public static final native long new_vx_state_participant_t();

    public static final native long new_vx_state_session_t();

    public static final native long new_vx_state_sessiongroup_t();

    public static final native long new_vx_system_stats_t();

    public static final native long new_vx_user_channel_t();

    public static final native long new_vx_voice_font_t();

    public static final native int notification_hand_lowered_get();

    public static final native int notification_hand_raised_get();

    public static final native int notification_max_get();

    public static final native int notification_min_get();

    public static final native int notification_not_typing_get();

    public static final native int notification_typing_get();

    public static final native int op_none_get();

    public static final native int op_safeupdate_get();

    public static final native int orientation_default_get();

    public static final native int orientation_legacy_get();

    public static final native int orientation_vivox_get();

    public static final native int part_focus_get();

    public static final native int part_moderator_get();

    public static final native int part_user_get();

    public static final native int participant_banned_get();

    public static final native int participant_diagnostic_state_speaking_while_mic_muted_get();

    public static final native int participant_diagnostic_state_speaking_while_mic_volume_zero_get();

    public static final native int participant_kicked_get();

    public static final native int participant_left_get();

    public static final native int participant_moderator_get();

    public static final native int participant_owner_get();

    public static final native int participant_timeout_get();

    public static final native int participant_user_get();

    public static final native int register_logging_handler(String str, String str2, int i);

    public static final native int register_message_notification_handler(String str, String str2);

    public static final native int req_account_anonymous_login_get();

    public static final native int req_account_authtoken_login_get();

    public static final native int req_account_buddy_delete_get();

    public static final native int req_account_buddy_search_get();

    public static final native int req_account_buddy_set_get();

    public static final native int req_account_buddygroup_delete_get();

    public static final native int req_account_buddygroup_set_get();

    public static final native int req_account_channel_add_acl_get();

    public static final native int req_account_channel_add_moderator_get();

    public static final native int req_account_channel_change_owner_get();

    public static final native int req_account_channel_create_get();

    public static final native int req_account_channel_delete_get();

    public static final native int req_account_channel_favorite_delete_get();

    public static final native int req_account_channel_favorite_group_delete_get();

    public static final native int req_account_channel_favorite_group_set_get();

    public static final native int req_account_channel_favorite_set_get();

    public static final native int req_account_channel_favorites_get_list_get();

    public static final native int req_account_channel_get_acl_get();

    public static final native int req_account_channel_get_info_get();

    public static final native int req_account_channel_get_moderators_get();

    public static final native int req_account_channel_get_participants_get();

    public static final native int req_account_channel_remove_acl_get();

    public static final native int req_account_channel_remove_moderator_get();

    public static final native int req_account_channel_search_get();

    public static final native int req_account_channel_update_get();

    public static final native int req_account_create_auto_accept_rule_get();

    public static final native int req_account_create_block_rule_get();

    public static final native int req_account_delete_auto_accept_rule_get();

    public static final native int req_account_delete_block_rule_get();

    public static final native int req_account_get_account_get();

    public static final native int req_account_get_session_fonts_get();

    public static final native int req_account_get_template_fonts_get();

    public static final native int req_account_list_auto_accept_rules_get();

    public static final native int req_account_list_block_rules_get();

    public static final native int req_account_list_buddies_and_groups_get();

    public static final native int req_account_login_get();

    public static final native int req_account_logout_get();

    public static final native int req_account_post_crash_dump_get();

    public static final native int req_account_send_message_get();

    public static final native int req_account_send_sms_get();

    public static final native int req_account_send_subscription_reply_get();

    public static final native int req_account_send_user_app_data_get();

    public static final native int req_account_set_login_properties_get();

    public static final native int req_account_set_presence_get();

    public static final native int req_account_update_account_get();

    public static final native int req_account_web_call_get();

    public static final native int req_aux_capture_audio_start_get();

    public static final native int req_aux_capture_audio_stop_get();

    public static final native int req_aux_connectivity_info_get();

    public static final native int req_aux_create_account_get();

    public static final native int req_aux_deactivate_account_get();

    public static final native int req_aux_diagnostic_state_dump_get();

    public static final native int req_aux_get_capture_devices_get();

    public static final native int req_aux_get_mic_level_get();

    public static final native int req_aux_get_render_devices_get();

    public static final native int req_aux_get_speaker_level_get();

    public static final native int req_aux_get_vad_properties_get();

    public static final native int req_aux_global_monitor_keyboard_mouse_get();

    public static final native int req_aux_notify_application_state_change_get();

    public static final native int req_aux_play_audio_buffer_get();

    public static final native int req_aux_reactivate_account_get();

    public static final native int req_aux_render_audio_modify_get();

    public static final native int req_aux_render_audio_start_get();

    public static final native int req_aux_render_audio_stop_get();

    public static final native int req_aux_reset_password_get();

    public static final native int req_aux_set_capture_device_get();

    public static final native int req_aux_set_idle_timeout_get();

    public static final native int req_aux_set_mic_level_get();

    public static final native int req_aux_set_render_device_get();

    public static final native int req_aux_set_speaker_level_get();

    public static final native int req_aux_set_vad_properties_get();

    public static final native int req_aux_start_buffer_capture_get();

    public static final native int req_channel_ban_user_get();

    public static final native int req_channel_get_banned_users_get();

    public static final native int req_channel_kick_user_get();

    public static final native int req_channel_mute_all_users_get();

    public static final native int req_channel_mute_user_get();

    public static final native int req_channel_set_lock_mode_get();

    public static final native int req_connector_create_get();

    public static final native int req_connector_get_local_audio_info_get();

    public static final native int req_connector_initiate_shutdown_get();

    public static final native int req_connector_mute_local_mic_get();

    public static final native int req_connector_mute_local_speaker_get();

    public static final native int req_connector_set_local_mic_volume_get();

    public static final native int req_connector_set_local_speaker_volume_get();

    public static final native int req_max_get();

    public static final native int req_none_get();

    public static final native int req_session_channel_invite_user_get();

    public static final native int req_session_create_get();

    public static final native int req_session_media_connect_get();

    public static final native int req_session_media_disconnect_get();

    public static final native int req_session_mute_local_speaker_get();

    public static final native int req_session_send_dtmf_get();

    public static final native int req_session_send_message_get();

    public static final native int req_session_send_notification_get();

    public static final native int req_session_set_3d_position_get();

    public static final native int req_session_set_local_speaker_volume_get();

    public static final native int req_session_set_participant_mute_for_me_get();

    public static final native int req_session_set_participant_volume_for_me_get();

    public static final native int req_session_set_voice_font_get();

    public static final native int req_session_terminate_get();

    public static final native int req_session_text_connect_get();

    public static final native int req_session_text_disconnect_get();

    public static final native int req_sessiongroup_add_session_get();

    public static final native int req_sessiongroup_control_audio_injection_get();

    public static final native int req_sessiongroup_control_playback_get();

    public static final native int req_sessiongroup_control_recording_get();

    public static final native int req_sessiongroup_create_get();

    public static final native int req_sessiongroup_get_stats_get();

    public static final native int req_sessiongroup_remove_session_get();

    public static final native int req_sessiongroup_reset_focus_get();

    public static final native int req_sessiongroup_set_focus_get();

    public static final native int req_sessiongroup_set_playback_options_get();

    public static final native int req_sessiongroup_set_session_3d_position_get();

    public static final native int req_sessiongroup_set_tx_all_sessions_get();

    public static final native int req_sessiongroup_set_tx_no_session_get();

    public static final native int req_sessiongroup_set_tx_session_get();

    public static final native int req_sessiongroup_terminate_get();

    public static final native int req_sessiongroup_unset_focus_get();

    public static final native long request_to_xml(long j, vx_req_base_t vx_req_base_tVar);

    public static final native int resp_account_anonymous_login_get();

    public static final native int resp_account_authtoken_login_get();

    public static final native int resp_account_buddy_delete_get();

    public static final native int resp_account_buddy_search_get();

    public static final native int resp_account_buddy_set_get();

    public static final native int resp_account_buddygroup_delete_get();

    public static final native int resp_account_buddygroup_set_get();

    public static final native int resp_account_channel_add_acl_get();

    public static final native int resp_account_channel_add_moderator_get();

    public static final native int resp_account_channel_change_owner_get();

    public static final native int resp_account_channel_create_get();

    public static final native int resp_account_channel_delete_get();

    public static final native int resp_account_channel_favorite_delete_get();

    public static final native int resp_account_channel_favorite_group_delete_get();

    public static final native int resp_account_channel_favorite_group_set_get();

    public static final native int resp_account_channel_favorite_set_get();

    public static final native int resp_account_channel_favorites_get_list_get();

    public static final native int resp_account_channel_get_acl_get();

    public static final native int resp_account_channel_get_info_get();

    public static final native int resp_account_channel_get_list_get();

    public static final native int resp_account_channel_get_moderators_get();

    public static final native int resp_account_channel_get_participants_get();

    public static final native int resp_account_channel_remove_acl_get();

    public static final native int resp_account_channel_remove_moderator_get();

    public static final native int resp_account_channel_search_get();

    public static final native int resp_account_channel_update_get();

    public static final native int resp_account_create_auto_accept_rule_get();

    public static final native int resp_account_create_block_rule_get();

    public static final native int resp_account_delete_auto_accept_rule_get();

    public static final native int resp_account_delete_block_rule_get();

    public static final native int resp_account_get_account_get();

    public static final native int resp_account_get_session_fonts_get();

    public static final native int resp_account_get_template_fonts_get();

    public static final native int resp_account_list_auto_accept_rules_get();

    public static final native int resp_account_list_block_rules_get();

    public static final native int resp_account_list_buddies_and_groups_get();

    public static final native int resp_account_login_get();

    public static final native int resp_account_logout_get();

    public static final native int resp_account_post_crash_dump_get();

    public static final native int resp_account_send_message_get();

    public static final native int resp_account_send_sms_get();

    public static final native int resp_account_send_subscription_reply_get();

    public static final native int resp_account_send_user_app_data_get();

    public static final native int resp_account_set_login_properties_get();

    public static final native int resp_account_set_presence_get();

    public static final native int resp_account_update_account_get();

    public static final native int resp_account_web_call_get();

    public static final native int resp_aux_capture_audio_start_get();

    public static final native int resp_aux_capture_audio_stop_get();

    public static final native int resp_aux_connectivity_info_get();

    public static final native int resp_aux_create_account_get();

    public static final native int resp_aux_deactivate_account_get();

    public static final native int resp_aux_diagnostic_state_dump_get();

    public static final native int resp_aux_get_capture_devices_get();

    public static final native int resp_aux_get_mic_level_get();

    public static final native int resp_aux_get_render_devices_get();

    public static final native int resp_aux_get_speaker_level_get();

    public static final native int resp_aux_get_vad_properties_get();

    public static final native int resp_aux_global_monitor_keyboard_mouse_get();

    public static final native int resp_aux_notify_application_state_change_get();

    public static final native int resp_aux_play_audio_buffer_get();

    public static final native int resp_aux_reactivate_account_get();

    public static final native int resp_aux_render_audio_modify_get();

    public static final native int resp_aux_render_audio_start_get();

    public static final native int resp_aux_render_audio_stop_get();

    public static final native int resp_aux_reset_password_get();

    public static final native int resp_aux_set_capture_device_get();

    public static final native int resp_aux_set_idle_timeout_get();

    public static final native int resp_aux_set_mic_level_get();

    public static final native int resp_aux_set_render_device_get();

    public static final native int resp_aux_set_speaker_level_get();

    public static final native int resp_aux_set_vad_properties_get();

    public static final native int resp_aux_start_buffer_capture_get();

    public static final native int resp_channel_ban_user_get();

    public static final native int resp_channel_get_banned_users_get();

    public static final native int resp_channel_kick_user_get();

    public static final native int resp_channel_mute_all_users_get();

    public static final native int resp_channel_mute_user_get();

    public static final native int resp_channel_set_lock_mode_get();

    public static final native int resp_connector_create_get();

    public static final native int resp_connector_get_local_audio_info_get();

    public static final native int resp_connector_initiate_shutdown_get();

    public static final native int resp_connector_mute_local_mic_get();

    public static final native int resp_connector_mute_local_speaker_get();

    public static final native int resp_connector_set_local_mic_volume_get();

    public static final native int resp_connector_set_local_speaker_volume_get();

    public static final native int resp_max_get();

    public static final native int resp_none_get();

    public static final native int resp_session_channel_invite_user_get();

    public static final native int resp_session_create_get();

    public static final native int resp_session_media_connect_get();

    public static final native int resp_session_media_disconnect_get();

    public static final native int resp_session_mute_local_speaker_get();

    public static final native int resp_session_send_dtmf_get();

    public static final native int resp_session_send_message_get();

    public static final native int resp_session_send_notification_get();

    public static final native int resp_session_set_3d_position_get();

    public static final native int resp_session_set_local_speaker_volume_get();

    public static final native int resp_session_set_participant_mute_for_me_get();

    public static final native int resp_session_set_participant_volume_for_me_get();

    public static final native int resp_session_set_voice_font_get();

    public static final native int resp_session_terminate_get();

    public static final native int resp_session_text_connect_get();

    public static final native int resp_session_text_disconnect_get();

    public static final native int resp_sessiongroup_add_session_get();

    public static final native int resp_sessiongroup_control_audio_injection_get();

    public static final native int resp_sessiongroup_control_playback_get();

    public static final native int resp_sessiongroup_control_recording_get();

    public static final native int resp_sessiongroup_create_get();

    public static final native int resp_sessiongroup_get_stats_get();

    public static final native int resp_sessiongroup_remove_session_get();

    public static final native int resp_sessiongroup_reset_focus_get();

    public static final native int resp_sessiongroup_set_focus_get();

    public static final native int resp_sessiongroup_set_playback_options_get();

    public static final native int resp_sessiongroup_set_session_3d_position_get();

    public static final native int resp_sessiongroup_set_tx_all_sessions_get();

    public static final native int resp_sessiongroup_set_tx_no_session_get();

    public static final native int resp_sessiongroup_set_tx_session_get();

    public static final native int resp_sessiongroup_terminate_get();

    public static final native int resp_sessiongroup_unset_focus_get();

    public static final native int rule_none_get();

    public static final native String sdk_string_to_string(long j);

    public static final native int session_handle_type_unique_get();

    public static final native int session_media_none_get();

    public static final native int session_notification_none_get();

    public static final native int session_text_disconnected_get();

    public static final native int sessiongroup_audio_injection_get();

    public static final native int sessiongroup_type_normal_get();

    public static final native int sessiongroup_type_playback_get();

    public static final native void set_request_cookie(long j, vx_req_base_t vx_req_base_tVar, String str);

    public static final native int status_free_get();

    public static final native int status_none_get();

    public static final native int status_not_free_get();

    public static final native int subscription_presence_get();

    public static final native int termination_status_none_get();

    public static final native int text_mode_disabled_get();

    public static final native int type_none_get();

    public static final native int type_root_get();

    public static final native int type_user_get();

    public static final native void vx_account_create(long j);

    public static final native void vx_account_free(long j, vx_account_t vx_account_tVar);

    public static final native String vx_account_t_carrier_get(long j, vx_account_t vx_account_tVar);

    public static final native void vx_account_t_carrier_set(long j, vx_account_t vx_account_tVar, String str);

    public static final native String vx_account_t_created_date_get(long j, vx_account_t vx_account_tVar);

    public static final native void vx_account_t_created_date_set(long j, vx_account_t vx_account_tVar, String str);

    public static final native String vx_account_t_displayname_get(long j, vx_account_t vx_account_tVar);

    public static final native void vx_account_t_displayname_set(long j, vx_account_t vx_account_tVar, String str);

    public static final native String vx_account_t_email_get(long j, vx_account_t vx_account_tVar);

    public static final native void vx_account_t_email_set(long j, vx_account_t vx_account_tVar, String str);

    public static final native String vx_account_t_firstname_get(long j, vx_account_t vx_account_tVar);

    public static final native void vx_account_t_firstname_set(long j, vx_account_t vx_account_tVar, String str);

    public static final native String vx_account_t_lastname_get(long j, vx_account_t vx_account_tVar);

    public static final native void vx_account_t_lastname_set(long j, vx_account_t vx_account_tVar, String str);

    public static final native String vx_account_t_phone_get(long j, vx_account_t vx_account_tVar);

    public static final native void vx_account_t_phone_set(long j, vx_account_t vx_account_tVar, String str);

    public static final native String vx_account_t_uri_get(long j, vx_account_t vx_account_tVar);

    public static final native void vx_account_t_uri_set(long j, vx_account_t vx_account_tVar, String str);

    public static final native String vx_account_t_username_get(long j, vx_account_t vx_account_tVar);

    public static final native void vx_account_t_username_set(long j, vx_account_t vx_account_tVar, String str);

    public static final native int vx_alloc_sdk_handle(String str, int i, long j);

    public static final native int vx_apply_font_to_file(String str, String str2, String str3);

    public static final native int vx_apply_font_to_file_return_energy_ratio(String str, String str2, String str3, long j);

    public static final native int vx_apply_font_to_vxz_file_return_energy_ratio(String str, String str2, String str3, long j);

    public static final native void vx_auto_accept_rule_create(long j);

    public static final native void vx_auto_accept_rule_free(long j, vx_auto_accept_rule_t vx_auto_accept_rule_tVar);

    public static final native String vx_auto_accept_rule_t_auto_accept_mask_get(long j, vx_auto_accept_rule_t vx_auto_accept_rule_tVar);

    public static final native void vx_auto_accept_rule_t_auto_accept_mask_set(long j, vx_auto_accept_rule_t vx_auto_accept_rule_tVar, String str);

    public static final native String vx_auto_accept_rule_t_auto_accept_nickname_get(long j, vx_auto_accept_rule_t vx_auto_accept_rule_tVar);

    public static final native void vx_auto_accept_rule_t_auto_accept_nickname_set(long j, vx_auto_accept_rule_t vx_auto_accept_rule_tVar, String str);

    public static final native int vx_auto_accept_rule_t_auto_add_as_buddy_get(long j, vx_auto_accept_rule_t vx_auto_accept_rule_tVar);

    public static final native void vx_auto_accept_rule_t_auto_add_as_buddy_set(long j, vx_auto_accept_rule_t vx_auto_accept_rule_tVar, int i);

    public static final native void vx_auto_accept_rules_create(int i, long j);

    public static final native void vx_auto_accept_rules_free(long j, int i);

    public static final native void vx_block_rule_create(long j);

    public static final native void vx_block_rule_free(long j, vx_block_rule_t vx_block_rule_tVar);

    public static final native String vx_block_rule_t_block_mask_get(long j, vx_block_rule_t vx_block_rule_tVar);

    public static final native void vx_block_rule_t_block_mask_set(long j, vx_block_rule_t vx_block_rule_tVar, String str);

    public static final native int vx_block_rule_t_presence_only_get(long j, vx_block_rule_t vx_block_rule_tVar);

    public static final native void vx_block_rule_t_presence_only_set(long j, vx_block_rule_t vx_block_rule_tVar, int i);

    public static final native void vx_block_rules_create(int i, long j);

    public static final native void vx_block_rules_free(long j, int i);

    public static final native void vx_buddy_create(long j);

    public static final native void vx_buddy_free(long j, vx_buddy_t vx_buddy_tVar);

    public static final native void vx_buddy_list_create(int i, long j);

    public static final native void vx_buddy_list_free(long j, int i);

    public static final native int vx_buddy_t_account_id_get(long j, vx_buddy_t vx_buddy_tVar);

    public static final native void vx_buddy_t_account_id_set(long j, vx_buddy_t vx_buddy_tVar, int i);

    public static final native String vx_buddy_t_account_name_get(long j, vx_buddy_t vx_buddy_tVar);

    public static final native void vx_buddy_t_account_name_set(long j, vx_buddy_t vx_buddy_tVar, String str);

    public static final native String vx_buddy_t_buddy_data_get(long j, vx_buddy_t vx_buddy_tVar);

    public static final native void vx_buddy_t_buddy_data_set(long j, vx_buddy_t vx_buddy_tVar, String str);

    public static final native String vx_buddy_t_buddy_uri_get(long j, vx_buddy_t vx_buddy_tVar);

    public static final native void vx_buddy_t_buddy_uri_set(long j, vx_buddy_t vx_buddy_tVar, String str);

    public static final native String vx_buddy_t_display_name_get(long j, vx_buddy_t vx_buddy_tVar);

    public static final native void vx_buddy_t_display_name_set(long j, vx_buddy_t vx_buddy_tVar, String str);

    public static final native int vx_buddy_t_parent_group_id_get(long j, vx_buddy_t vx_buddy_tVar);

    public static final native void vx_buddy_t_parent_group_id_set(long j, vx_buddy_t vx_buddy_tVar, int i);

    public static final native void vx_channel_create(long j);

    public static final native void vx_channel_favorite_create(long j);

    public static final native void vx_channel_favorite_free(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_group_create(long j);

    public static final native void vx_channel_favorite_group_free(long j, vx_channel_favorite_group_t vx_channel_favorite_group_tVar);

    public static final native void vx_channel_favorite_group_list_create(int i, long j);

    public static final native void vx_channel_favorite_group_list_free(long j, int i);

    public static final native String vx_channel_favorite_group_t_favorite_group_data_get(long j, vx_channel_favorite_group_t vx_channel_favorite_group_tVar);

    public static final native void vx_channel_favorite_group_t_favorite_group_data_set(long j, vx_channel_favorite_group_t vx_channel_favorite_group_tVar, String str);

    public static final native int vx_channel_favorite_group_t_favorite_group_id_get(long j, vx_channel_favorite_group_t vx_channel_favorite_group_tVar);

    public static final native void vx_channel_favorite_group_t_favorite_group_id_set(long j, vx_channel_favorite_group_t vx_channel_favorite_group_tVar, int i);

    public static final native String vx_channel_favorite_group_t_favorite_group_modified_get(long j, vx_channel_favorite_group_t vx_channel_favorite_group_tVar);

    public static final native void vx_channel_favorite_group_t_favorite_group_modified_set(long j, vx_channel_favorite_group_t vx_channel_favorite_group_tVar, String str);

    public static final native String vx_channel_favorite_group_t_favorite_group_name_get(long j, vx_channel_favorite_group_t vx_channel_favorite_group_tVar);

    public static final native void vx_channel_favorite_group_t_favorite_group_name_set(long j, vx_channel_favorite_group_t vx_channel_favorite_group_tVar, String str);

    public static final native void vx_channel_favorite_list_create(int i, long j);

    public static final native void vx_channel_favorite_list_free(long j, int i);

    public static final native int vx_channel_favorite_t_channel_active_participants_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_channel_active_participants_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, int i);

    public static final native int vx_channel_favorite_t_channel_capacity_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_channel_capacity_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, int i);

    public static final native String vx_channel_favorite_t_channel_description_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_channel_description_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, String str);

    public static final native int vx_channel_favorite_t_channel_is_persistent_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_channel_is_persistent_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, int i);

    public static final native int vx_channel_favorite_t_channel_is_protected_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_channel_is_protected_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, int i);

    public static final native int vx_channel_favorite_t_channel_limit_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_channel_limit_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, int i);

    public static final native String vx_channel_favorite_t_channel_modified_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_channel_modified_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, String str);

    public static final native String vx_channel_favorite_t_channel_owner_display_name_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_channel_owner_display_name_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, String str);

    public static final native String vx_channel_favorite_t_channel_owner_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_channel_owner_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, String str);

    public static final native String vx_channel_favorite_t_channel_owner_user_name_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_channel_owner_user_name_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, String str);

    public static final native int vx_channel_favorite_t_channel_size_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_channel_size_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, int i);

    public static final native String vx_channel_favorite_t_channel_uri_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_channel_uri_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, String str);

    public static final native String vx_channel_favorite_t_favorite_data_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_favorite_data_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, String str);

    public static final native String vx_channel_favorite_t_favorite_display_name_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_favorite_display_name_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, String str);

    public static final native int vx_channel_favorite_t_favorite_group_id_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_favorite_group_id_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, int i);

    public static final native int vx_channel_favorite_t_favorite_id_get(long j, vx_channel_favorite_t vx_channel_favorite_tVar);

    public static final native void vx_channel_favorite_t_favorite_id_set(long j, vx_channel_favorite_t vx_channel_favorite_tVar, int i);

    public static final native void vx_channel_free(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_list_create(int i, long j);

    public static final native void vx_channel_list_free(long j, int i);

    public static final native int vx_channel_t_active_participants_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_active_participants_set(long j, vx_channel_t vx_channel_tVar, int i);

    public static final native int vx_channel_t_capacity_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_capacity_set(long j, vx_channel_t vx_channel_tVar, int i);

    public static final native String vx_channel_t_channel_desc_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_channel_desc_set(long j, vx_channel_t vx_channel_tVar, String str);

    public static final native int vx_channel_t_channel_id_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_channel_id_set(long j, vx_channel_t vx_channel_tVar, int i);

    public static final native String vx_channel_t_channel_name_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_channel_name_set(long j, vx_channel_t vx_channel_tVar, String str);

    public static final native String vx_channel_t_channel_uri_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_channel_uri_set(long j, vx_channel_t vx_channel_tVar, String str);

    public static final native int vx_channel_t_clamping_dist_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_clamping_dist_set(long j, vx_channel_t vx_channel_tVar, int i);

    public static final native int vx_channel_t_dist_model_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_dist_model_set(long j, vx_channel_t vx_channel_tVar, int i);

    public static final native int vx_channel_t_encrypt_audio_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_encrypt_audio_set(long j, vx_channel_t vx_channel_tVar, int i);

    public static final native String vx_channel_t_host_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_host_set(long j, vx_channel_t vx_channel_tVar, String str);

    public static final native int vx_channel_t_is_persistent_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_is_persistent_set(long j, vx_channel_t vx_channel_tVar, int i);

    public static final native int vx_channel_t_is_protected_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_is_protected_set(long j, vx_channel_t vx_channel_tVar, int i);

    public static final native int vx_channel_t_limit_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_limit_set(long j, vx_channel_t vx_channel_tVar, int i);

    public static final native double vx_channel_t_max_gain_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_max_gain_set(long j, vx_channel_t vx_channel_tVar, double d);

    public static final native int vx_channel_t_max_range_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_max_range_set(long j, vx_channel_t vx_channel_tVar, int i);

    public static final native int vx_channel_t_mode_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_mode_set(long j, vx_channel_t vx_channel_tVar, int i);

    public static final native String vx_channel_t_modified_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_modified_set(long j, vx_channel_t vx_channel_tVar, String str);

    public static final native String vx_channel_t_owner_display_name_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_owner_display_name_set(long j, vx_channel_t vx_channel_tVar, String str);

    public static final native String vx_channel_t_owner_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_owner_set(long j, vx_channel_t vx_channel_tVar, String str);

    public static final native String vx_channel_t_owner_user_name_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_owner_user_name_set(long j, vx_channel_t vx_channel_tVar, String str);

    public static final native double vx_channel_t_roll_off_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_roll_off_set(long j, vx_channel_t vx_channel_tVar, double d);

    public static final native int vx_channel_t_size_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_size_set(long j, vx_channel_t vx_channel_tVar, int i);

    public static final native int vx_channel_t_type_get(long j, vx_channel_t vx_channel_tVar);

    public static final native void vx_channel_t_type_set(long j, vx_channel_t vx_channel_tVar, int i);

    public static final native void vx_connectivity_test_result_create(long j, int i);

    public static final native void vx_connectivity_test_result_free(long j, vx_connectivity_test_result_t vx_connectivity_test_result_tVar);

    public static final native String vx_connectivity_test_result_t_test_additional_info_get(long j, vx_connectivity_test_result_t vx_connectivity_test_result_tVar);

    public static final native void vx_connectivity_test_result_t_test_additional_info_set(long j, vx_connectivity_test_result_t vx_connectivity_test_result_tVar, String str);

    public static final native int vx_connectivity_test_result_t_test_error_code_get(long j, vx_connectivity_test_result_t vx_connectivity_test_result_tVar);

    public static final native void vx_connectivity_test_result_t_test_error_code_set(long j, vx_connectivity_test_result_t vx_connectivity_test_result_tVar, int i);

    public static final native int vx_connectivity_test_result_t_test_type_get(long j, vx_connectivity_test_result_t vx_connectivity_test_result_tVar);

    public static final native void vx_connectivity_test_result_t_test_type_set(long j, vx_connectivity_test_result_t vx_connectivity_test_result_tVar, int i);

    public static final native void vx_connectivity_test_results_create(int i, long j);

    public static final native void vx_connectivity_test_results_free(long j, int i);

    public static final native void vx_cookie_create(String str, long j);

    public static final native void vx_cookie_free(long j);

    public static final native long vx_copy_audioBuffer(long j);

    public static final native int vx_create_account(String str, String str2, String str3, String str4, String str5);

    public static final native int vx_delete_crash_dump(int i);

    public static final native void vx_device_create(long j);

    public static final native void vx_device_free(long j, vx_device_t vx_device_tVar);

    public static final native String vx_device_t_device_get(long j, vx_device_t vx_device_tVar);

    public static final native void vx_device_t_device_set(long j, vx_device_t vx_device_tVar, String str);

    public static final native int vx_device_t_device_type_get(long j, vx_device_t vx_device_tVar);

    public static final native void vx_device_t_device_type_set(long j, vx_device_t vx_device_tVar, int i);

    public static final native String vx_device_t_display_name_get(long j, vx_device_t vx_device_tVar);

    public static final native void vx_device_t_display_name_set(long j, vx_device_t vx_device_tVar, String str);

    public static final native int vx_device_type_default_system_get();

    public static final native int vx_device_type_null_get();

    public static final native int vx_device_type_specific_device_get();

    public static final native void vx_devices_create(int i, long j);

    public static final native void vx_devices_free(long j, int i);

    public static final native void vx_event_to_xml(long j, long j2);

    public static final native String vx_evt_account_login_state_change_t_account_handle_get(long j, vx_evt_account_login_state_change_t vx_evt_account_login_state_change_tVar);

    public static final native void vx_evt_account_login_state_change_t_account_handle_set(long j, vx_evt_account_login_state_change_t vx_evt_account_login_state_change_tVar, String str);

    public static final native long vx_evt_account_login_state_change_t_base_get(long j, vx_evt_account_login_state_change_t vx_evt_account_login_state_change_tVar);

    public static final native void vx_evt_account_login_state_change_t_base_set(long j, vx_evt_account_login_state_change_t vx_evt_account_login_state_change_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_account_login_state_change_t_cookie_get(long j, vx_evt_account_login_state_change_t vx_evt_account_login_state_change_tVar);

    public static final native void vx_evt_account_login_state_change_t_cookie_set(long j, vx_evt_account_login_state_change_t vx_evt_account_login_state_change_tVar, String str);

    public static final native int vx_evt_account_login_state_change_t_state_get(long j, vx_evt_account_login_state_change_t vx_evt_account_login_state_change_tVar);

    public static final native void vx_evt_account_login_state_change_t_state_set(long j, vx_evt_account_login_state_change_t vx_evt_account_login_state_change_tVar, int i);

    public static final native int vx_evt_account_login_state_change_t_status_code_get(long j, vx_evt_account_login_state_change_t vx_evt_account_login_state_change_tVar);

    public static final native void vx_evt_account_login_state_change_t_status_code_set(long j, vx_evt_account_login_state_change_t vx_evt_account_login_state_change_tVar, int i);

    public static final native String vx_evt_account_login_state_change_t_status_string_get(long j, vx_evt_account_login_state_change_t vx_evt_account_login_state_change_tVar);

    public static final native void vx_evt_account_login_state_change_t_status_string_set(long j, vx_evt_account_login_state_change_t vx_evt_account_login_state_change_tVar, String str);

    public static final native long vx_evt_account_login_state_change_t_vcookie_get(long j, vx_evt_account_login_state_change_t vx_evt_account_login_state_change_tVar);

    public static final native void vx_evt_account_login_state_change_t_vcookie_set(long j, vx_evt_account_login_state_change_t vx_evt_account_login_state_change_tVar, long j2);

    public static final native long vx_evt_aux_audio_properties_t_base_get(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar);

    public static final native void vx_evt_aux_audio_properties_t_base_set(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native double vx_evt_aux_audio_properties_t_mic_energy_get(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar);

    public static final native void vx_evt_aux_audio_properties_t_mic_energy_set(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar, double d);

    public static final native int vx_evt_aux_audio_properties_t_mic_is_active_get(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar);

    public static final native void vx_evt_aux_audio_properties_t_mic_is_active_set(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar, int i);

    public static final native int vx_evt_aux_audio_properties_t_mic_volume_get(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar);

    public static final native void vx_evt_aux_audio_properties_t_mic_volume_set(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar, int i);

    public static final native double vx_evt_aux_audio_properties_t_speaker_energy_get(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar);

    public static final native void vx_evt_aux_audio_properties_t_speaker_energy_set(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar, double d);

    public static final native int vx_evt_aux_audio_properties_t_speaker_is_active_get(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar);

    public static final native void vx_evt_aux_audio_properties_t_speaker_is_active_set(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar, int i);

    public static final native int vx_evt_aux_audio_properties_t_speaker_volume_get(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar);

    public static final native void vx_evt_aux_audio_properties_t_speaker_volume_set(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar, int i);

    public static final native int vx_evt_aux_audio_properties_t_state_get(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar);

    public static final native void vx_evt_aux_audio_properties_t_state_set(long j, vx_evt_aux_audio_properties_t vx_evt_aux_audio_properties_tVar, int i);

    public static final native String vx_evt_base_t_extended_status_info_get(long j, vx_evt_base_t vx_evt_base_tVar);

    public static final native void vx_evt_base_t_extended_status_info_set(long j, vx_evt_base_t vx_evt_base_tVar, String str);

    public static final native long vx_evt_base_t_message_get(long j, vx_evt_base_t vx_evt_base_tVar);

    public static final native void vx_evt_base_t_message_set(long j, vx_evt_base_t vx_evt_base_tVar, long j2, vx_message_base_t vx_message_base_tVar);

    public static final native int vx_evt_base_t_type_get(long j, vx_evt_base_t vx_evt_base_tVar);

    public static final native void vx_evt_base_t_type_set(long j, vx_evt_base_t vx_evt_base_tVar, int i);

    public static final native String vx_evt_buddy_and_group_list_changed_t_account_handle_get(long j, vx_evt_buddy_and_group_list_changed_t vx_evt_buddy_and_group_list_changed_tVar);

    public static final native void vx_evt_buddy_and_group_list_changed_t_account_handle_set(long j, vx_evt_buddy_and_group_list_changed_t vx_evt_buddy_and_group_list_changed_tVar, String str);

    public static final native long vx_evt_buddy_and_group_list_changed_t_base_get(long j, vx_evt_buddy_and_group_list_changed_t vx_evt_buddy_and_group_list_changed_tVar);

    public static final native void vx_evt_buddy_and_group_list_changed_t_base_set(long j, vx_evt_buddy_and_group_list_changed_t vx_evt_buddy_and_group_list_changed_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native long vx_evt_buddy_and_group_list_changed_t_buddies_get(long j, vx_evt_buddy_and_group_list_changed_t vx_evt_buddy_and_group_list_changed_tVar);

    public static final native void vx_evt_buddy_and_group_list_changed_t_buddies_set(long j, vx_evt_buddy_and_group_list_changed_t vx_evt_buddy_and_group_list_changed_tVar, long j2);

    public static final native int vx_evt_buddy_and_group_list_changed_t_buddy_count_get(long j, vx_evt_buddy_and_group_list_changed_t vx_evt_buddy_and_group_list_changed_tVar);

    public static final native void vx_evt_buddy_and_group_list_changed_t_buddy_count_set(long j, vx_evt_buddy_and_group_list_changed_t vx_evt_buddy_and_group_list_changed_tVar, int i);

    public static final native long vx_evt_buddy_and_group_list_changed_t_get_buddies_item(long j, vx_evt_buddy_and_group_list_changed_t vx_evt_buddy_and_group_list_changed_tVar, int i);

    public static final native long vx_evt_buddy_and_group_list_changed_t_get_groups_item(long j, vx_evt_buddy_and_group_list_changed_t vx_evt_buddy_and_group_list_changed_tVar, int i);

    public static final native int vx_evt_buddy_and_group_list_changed_t_group_count_get(long j, vx_evt_buddy_and_group_list_changed_t vx_evt_buddy_and_group_list_changed_tVar);

    public static final native void vx_evt_buddy_and_group_list_changed_t_group_count_set(long j, vx_evt_buddy_and_group_list_changed_t vx_evt_buddy_and_group_list_changed_tVar, int i);

    public static final native long vx_evt_buddy_and_group_list_changed_t_groups_get(long j, vx_evt_buddy_and_group_list_changed_t vx_evt_buddy_and_group_list_changed_tVar);

    public static final native void vx_evt_buddy_and_group_list_changed_t_groups_set(long j, vx_evt_buddy_and_group_list_changed_t vx_evt_buddy_and_group_list_changed_tVar, long j2);

    public static final native String vx_evt_buddy_changed_t_account_handle_get(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar);

    public static final native void vx_evt_buddy_changed_t_account_handle_set(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar, String str);

    public static final native int vx_evt_buddy_changed_t_account_id_get(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar);

    public static final native void vx_evt_buddy_changed_t_account_id_set(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar, int i);

    public static final native long vx_evt_buddy_changed_t_base_get(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar);

    public static final native void vx_evt_buddy_changed_t_base_set(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_buddy_changed_t_buddy_data_get(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar);

    public static final native void vx_evt_buddy_changed_t_buddy_data_set(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar, String str);

    public static final native String vx_evt_buddy_changed_t_buddy_uri_get(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar);

    public static final native void vx_evt_buddy_changed_t_buddy_uri_set(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar, String str);

    public static final native int vx_evt_buddy_changed_t_change_type_get(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar);

    public static final native void vx_evt_buddy_changed_t_change_type_set(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar, int i);

    public static final native String vx_evt_buddy_changed_t_display_name_get(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar);

    public static final native void vx_evt_buddy_changed_t_display_name_set(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar, String str);

    public static final native int vx_evt_buddy_changed_t_group_id_get(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar);

    public static final native void vx_evt_buddy_changed_t_group_id_set(long j, vx_evt_buddy_changed_t vx_evt_buddy_changed_tVar, int i);

    public static final native String vx_evt_buddy_group_changed_t_account_handle_get(long j, vx_evt_buddy_group_changed_t vx_evt_buddy_group_changed_tVar);

    public static final native void vx_evt_buddy_group_changed_t_account_handle_set(long j, vx_evt_buddy_group_changed_t vx_evt_buddy_group_changed_tVar, String str);

    public static final native long vx_evt_buddy_group_changed_t_base_get(long j, vx_evt_buddy_group_changed_t vx_evt_buddy_group_changed_tVar);

    public static final native void vx_evt_buddy_group_changed_t_base_set(long j, vx_evt_buddy_group_changed_t vx_evt_buddy_group_changed_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native int vx_evt_buddy_group_changed_t_change_type_get(long j, vx_evt_buddy_group_changed_t vx_evt_buddy_group_changed_tVar);

    public static final native void vx_evt_buddy_group_changed_t_change_type_set(long j, vx_evt_buddy_group_changed_t vx_evt_buddy_group_changed_tVar, int i);

    public static final native String vx_evt_buddy_group_changed_t_group_data_get(long j, vx_evt_buddy_group_changed_t vx_evt_buddy_group_changed_tVar);

    public static final native void vx_evt_buddy_group_changed_t_group_data_set(long j, vx_evt_buddy_group_changed_t vx_evt_buddy_group_changed_tVar, String str);

    public static final native int vx_evt_buddy_group_changed_t_group_id_get(long j, vx_evt_buddy_group_changed_t vx_evt_buddy_group_changed_tVar);

    public static final native void vx_evt_buddy_group_changed_t_group_id_set(long j, vx_evt_buddy_group_changed_t vx_evt_buddy_group_changed_tVar, int i);

    public static final native String vx_evt_buddy_group_changed_t_group_name_get(long j, vx_evt_buddy_group_changed_t vx_evt_buddy_group_changed_tVar);

    public static final native void vx_evt_buddy_group_changed_t_group_name_set(long j, vx_evt_buddy_group_changed_t vx_evt_buddy_group_changed_tVar, String str);

    public static final native String vx_evt_buddy_presence_t_account_handle_get(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar);

    public static final native void vx_evt_buddy_presence_t_account_handle_set(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar, String str);

    public static final native String vx_evt_buddy_presence_t_application_get(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar);

    public static final native void vx_evt_buddy_presence_t_application_set(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar, String str);

    public static final native long vx_evt_buddy_presence_t_base_get(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar);

    public static final native void vx_evt_buddy_presence_t_base_set(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_buddy_presence_t_buddy_uri_get(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar);

    public static final native void vx_evt_buddy_presence_t_buddy_uri_set(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar, String str);

    public static final native String vx_evt_buddy_presence_t_contact_get(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar);

    public static final native void vx_evt_buddy_presence_t_contact_set(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar, String str);

    public static final native String vx_evt_buddy_presence_t_custom_message_get(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar);

    public static final native void vx_evt_buddy_presence_t_custom_message_set(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar, String str);

    public static final native String vx_evt_buddy_presence_t_displayname_get(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar);

    public static final native void vx_evt_buddy_presence_t_displayname_set(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar, String str);

    public static final native String vx_evt_buddy_presence_t_id_get(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar);

    public static final native void vx_evt_buddy_presence_t_id_set(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar, String str);

    public static final native int vx_evt_buddy_presence_t_presence_get(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar);

    public static final native void vx_evt_buddy_presence_t_presence_set(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar, int i);

    public static final native String vx_evt_buddy_presence_t_priority_get(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar);

    public static final native void vx_evt_buddy_presence_t_priority_set(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar, String str);

    public static final native int vx_evt_buddy_presence_t_state_get(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar);

    public static final native void vx_evt_buddy_presence_t_state_set(long j, vx_evt_buddy_presence_t vx_evt_buddy_presence_tVar, int i);

    public static final native long vx_evt_idle_state_changed_t_base_get(long j, vx_evt_idle_state_changed_t vx_evt_idle_state_changed_tVar);

    public static final native void vx_evt_idle_state_changed_t_base_set(long j, vx_evt_idle_state_changed_t vx_evt_idle_state_changed_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native int vx_evt_idle_state_changed_t_is_idle_get(long j, vx_evt_idle_state_changed_t vx_evt_idle_state_changed_tVar);

    public static final native void vx_evt_idle_state_changed_t_is_idle_set(long j, vx_evt_idle_state_changed_t vx_evt_idle_state_changed_tVar, int i);

    public static final native long vx_evt_keyboard_mouse_t_base_get(long j, vx_evt_keyboard_mouse_t vx_evt_keyboard_mouse_tVar);

    public static final native void vx_evt_keyboard_mouse_t_base_set(long j, vx_evt_keyboard_mouse_t vx_evt_keyboard_mouse_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native int vx_evt_keyboard_mouse_t_is_down_get(long j, vx_evt_keyboard_mouse_t vx_evt_keyboard_mouse_tVar);

    public static final native void vx_evt_keyboard_mouse_t_is_down_set(long j, vx_evt_keyboard_mouse_t vx_evt_keyboard_mouse_tVar, int i);

    public static final native String vx_evt_keyboard_mouse_t_name_get(long j, vx_evt_keyboard_mouse_t vx_evt_keyboard_mouse_tVar);

    public static final native void vx_evt_keyboard_mouse_t_name_set(long j, vx_evt_keyboard_mouse_t vx_evt_keyboard_mouse_tVar, String str);

    public static final native long vx_evt_media_completion_t_base_get(long j, vx_evt_media_completion_t vx_evt_media_completion_tVar);

    public static final native void vx_evt_media_completion_t_base_set(long j, vx_evt_media_completion_t vx_evt_media_completion_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native int vx_evt_media_completion_t_completion_type_get(long j, vx_evt_media_completion_t vx_evt_media_completion_tVar);

    public static final native void vx_evt_media_completion_t_completion_type_set(long j, vx_evt_media_completion_t vx_evt_media_completion_tVar, int i);

    public static final native String vx_evt_media_completion_t_sessiongroup_handle_get(long j, vx_evt_media_completion_t vx_evt_media_completion_tVar);

    public static final native void vx_evt_media_completion_t_sessiongroup_handle_set(long j, vx_evt_media_completion_t vx_evt_media_completion_tVar, String str);

    public static final native long vx_evt_media_stream_updated_t_base_get(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar);

    public static final native void vx_evt_media_stream_updated_t_base_set(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_media_stream_updated_t_durable_media_id_get(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar);

    public static final native void vx_evt_media_stream_updated_t_durable_media_id_set(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar, String str);

    public static final native int vx_evt_media_stream_updated_t_incoming_get(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar);

    public static final native void vx_evt_media_stream_updated_t_incoming_set(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar, int i);

    public static final native String vx_evt_media_stream_updated_t_media_probe_server_get(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar);

    public static final native void vx_evt_media_stream_updated_t_media_probe_server_set(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar, String str);

    public static final native String vx_evt_media_stream_updated_t_session_handle_get(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar);

    public static final native void vx_evt_media_stream_updated_t_session_handle_set(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar, String str);

    public static final native String vx_evt_media_stream_updated_t_sessiongroup_handle_get(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar);

    public static final native void vx_evt_media_stream_updated_t_sessiongroup_handle_set(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar, String str);

    public static final native int vx_evt_media_stream_updated_t_state_get(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar);

    public static final native void vx_evt_media_stream_updated_t_state_set(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar, int i);

    public static final native int vx_evt_media_stream_updated_t_status_code_get(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar);

    public static final native void vx_evt_media_stream_updated_t_status_code_set(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar, int i);

    public static final native String vx_evt_media_stream_updated_t_status_string_get(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar);

    public static final native void vx_evt_media_stream_updated_t_status_string_set(long j, vx_evt_media_stream_updated_t vx_evt_media_stream_updated_tVar, String str);

    public static final native String vx_evt_message_t_alias_username_get(long j, vx_evt_message_t vx_evt_message_tVar);

    public static final native void vx_evt_message_t_alias_username_set(long j, vx_evt_message_t vx_evt_message_tVar, String str);

    public static final native String vx_evt_message_t_application_get(long j, vx_evt_message_t vx_evt_message_tVar);

    public static final native void vx_evt_message_t_application_set(long j, vx_evt_message_t vx_evt_message_tVar, String str);

    public static final native long vx_evt_message_t_base_get(long j, vx_evt_message_t vx_evt_message_tVar);

    public static final native void vx_evt_message_t_base_set(long j, vx_evt_message_t vx_evt_message_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_message_t_message_body_get(long j, vx_evt_message_t vx_evt_message_tVar);

    public static final native void vx_evt_message_t_message_body_set(long j, vx_evt_message_t vx_evt_message_tVar, String str);

    public static final native String vx_evt_message_t_message_header_get(long j, vx_evt_message_t vx_evt_message_tVar);

    public static final native void vx_evt_message_t_message_header_set(long j, vx_evt_message_t vx_evt_message_tVar, String str);

    public static final native String vx_evt_message_t_participant_displayname_get(long j, vx_evt_message_t vx_evt_message_tVar);

    public static final native void vx_evt_message_t_participant_displayname_set(long j, vx_evt_message_t vx_evt_message_tVar, String str);

    public static final native String vx_evt_message_t_participant_uri_get(long j, vx_evt_message_t vx_evt_message_tVar);

    public static final native void vx_evt_message_t_participant_uri_set(long j, vx_evt_message_t vx_evt_message_tVar, String str);

    public static final native String vx_evt_message_t_session_handle_get(long j, vx_evt_message_t vx_evt_message_tVar);

    public static final native void vx_evt_message_t_session_handle_set(long j, vx_evt_message_t vx_evt_message_tVar, String str);

    public static final native String vx_evt_message_t_sessiongroup_handle_get(long j, vx_evt_message_t vx_evt_message_tVar);

    public static final native void vx_evt_message_t_sessiongroup_handle_set(long j, vx_evt_message_t vx_evt_message_tVar, String str);

    public static final native int vx_evt_message_t_state_get(long j, vx_evt_message_t vx_evt_message_tVar);

    public static final native void vx_evt_message_t_state_set(long j, vx_evt_message_t vx_evt_message_tVar, int i);

    public static final native String vx_evt_network_message_t_account_handle_get(long j, vx_evt_network_message_t vx_evt_network_message_tVar);

    public static final native void vx_evt_network_message_t_account_handle_set(long j, vx_evt_network_message_t vx_evt_network_message_tVar, String str);

    public static final native long vx_evt_network_message_t_base_get(long j, vx_evt_network_message_t vx_evt_network_message_tVar);

    public static final native void vx_evt_network_message_t_base_set(long j, vx_evt_network_message_t vx_evt_network_message_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_network_message_t_content_get(long j, vx_evt_network_message_t vx_evt_network_message_tVar);

    public static final native void vx_evt_network_message_t_content_set(long j, vx_evt_network_message_t vx_evt_network_message_tVar, String str);

    public static final native String vx_evt_network_message_t_content_type_get(long j, vx_evt_network_message_t vx_evt_network_message_tVar);

    public static final native void vx_evt_network_message_t_content_type_set(long j, vx_evt_network_message_t vx_evt_network_message_tVar, String str);

    public static final native int vx_evt_network_message_t_network_message_type_get(long j, vx_evt_network_message_t vx_evt_network_message_tVar);

    public static final native void vx_evt_network_message_t_network_message_type_set(long j, vx_evt_network_message_t vx_evt_network_message_tVar, int i);

    public static final native String vx_evt_network_message_t_receiver_alias_username_get(long j, vx_evt_network_message_t vx_evt_network_message_tVar);

    public static final native void vx_evt_network_message_t_receiver_alias_username_set(long j, vx_evt_network_message_t vx_evt_network_message_tVar, String str);

    public static final native String vx_evt_network_message_t_sender_alias_username_get(long j, vx_evt_network_message_t vx_evt_network_message_tVar);

    public static final native void vx_evt_network_message_t_sender_alias_username_set(long j, vx_evt_network_message_t vx_evt_network_message_tVar, String str);

    public static final native String vx_evt_network_message_t_sender_display_name_get(long j, vx_evt_network_message_t vx_evt_network_message_tVar);

    public static final native void vx_evt_network_message_t_sender_display_name_set(long j, vx_evt_network_message_t vx_evt_network_message_tVar, String str);

    public static final native String vx_evt_network_message_t_sender_uri_get(long j, vx_evt_network_message_t vx_evt_network_message_tVar);

    public static final native void vx_evt_network_message_t_sender_uri_set(long j, vx_evt_network_message_t vx_evt_network_message_tVar, String str);

    public static final native int vx_evt_network_message_type_admin_message_get();

    public static final native int vx_evt_network_message_type_offline_message_get();

    public static final native int vx_evt_network_message_type_sessionless_message_get();

    public static final native String vx_evt_participant_added_t_account_name_get(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar);

    public static final native void vx_evt_participant_added_t_account_name_set(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar, String str);

    public static final native String vx_evt_participant_added_t_alias_username_get(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar);

    public static final native void vx_evt_participant_added_t_alias_username_set(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar, String str);

    public static final native String vx_evt_participant_added_t_application_get(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar);

    public static final native void vx_evt_participant_added_t_application_set(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar, String str);

    public static final native long vx_evt_participant_added_t_base_get(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar);

    public static final native void vx_evt_participant_added_t_base_set(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_participant_added_t_display_name_get(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar);

    public static final native void vx_evt_participant_added_t_display_name_set(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar, String str);

    public static final native String vx_evt_participant_added_t_displayname_get(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar);

    public static final native void vx_evt_participant_added_t_displayname_set(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar, String str);

    public static final native int vx_evt_participant_added_t_is_anonymous_login_get(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar);

    public static final native void vx_evt_participant_added_t_is_anonymous_login_set(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar, int i);

    public static final native int vx_evt_participant_added_t_participant_type_get(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar);

    public static final native void vx_evt_participant_added_t_participant_type_set(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar, int i);

    public static final native String vx_evt_participant_added_t_participant_uri_get(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar);

    public static final native void vx_evt_participant_added_t_participant_uri_set(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar, String str);

    public static final native String vx_evt_participant_added_t_session_handle_get(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar);

    public static final native void vx_evt_participant_added_t_session_handle_set(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar, String str);

    public static final native String vx_evt_participant_added_t_sessiongroup_handle_get(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar);

    public static final native void vx_evt_participant_added_t_sessiongroup_handle_set(long j, vx_evt_participant_added_t vx_evt_participant_added_tVar, String str);

    public static final native String vx_evt_participant_removed_t_account_name_get(long j, vx_evt_participant_removed_t vx_evt_participant_removed_tVar);

    public static final native void vx_evt_participant_removed_t_account_name_set(long j, vx_evt_participant_removed_t vx_evt_participant_removed_tVar, String str);

    public static final native String vx_evt_participant_removed_t_alias_username_get(long j, vx_evt_participant_removed_t vx_evt_participant_removed_tVar);

    public static final native void vx_evt_participant_removed_t_alias_username_set(long j, vx_evt_participant_removed_t vx_evt_participant_removed_tVar, String str);

    public static final native long vx_evt_participant_removed_t_base_get(long j, vx_evt_participant_removed_t vx_evt_participant_removed_tVar);

    public static final native void vx_evt_participant_removed_t_base_set(long j, vx_evt_participant_removed_t vx_evt_participant_removed_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_participant_removed_t_participant_uri_get(long j, vx_evt_participant_removed_t vx_evt_participant_removed_tVar);

    public static final native void vx_evt_participant_removed_t_participant_uri_set(long j, vx_evt_participant_removed_t vx_evt_participant_removed_tVar, String str);

    public static final native int vx_evt_participant_removed_t_reason_get(long j, vx_evt_participant_removed_t vx_evt_participant_removed_tVar);

    public static final native void vx_evt_participant_removed_t_reason_set(long j, vx_evt_participant_removed_t vx_evt_participant_removed_tVar, int i);

    public static final native String vx_evt_participant_removed_t_session_handle_get(long j, vx_evt_participant_removed_t vx_evt_participant_removed_tVar);

    public static final native void vx_evt_participant_removed_t_session_handle_set(long j, vx_evt_participant_removed_t vx_evt_participant_removed_tVar, String str);

    public static final native String vx_evt_participant_removed_t_sessiongroup_handle_get(long j, vx_evt_participant_removed_t vx_evt_participant_removed_tVar);

    public static final native void vx_evt_participant_removed_t_sessiongroup_handle_set(long j, vx_evt_participant_removed_t vx_evt_participant_removed_tVar, String str);

    public static final native int vx_evt_participant_updated_t_active_media_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_active_media_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, int i);

    public static final native String vx_evt_participant_updated_t_alias_username_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_alias_username_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, String str);

    public static final native long vx_evt_participant_updated_t_base_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_base_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native int vx_evt_participant_updated_t_diagnostic_state_count_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_diagnostic_state_count_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, int i);

    public static final native long vx_evt_participant_updated_t_diagnostic_states_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_diagnostic_states_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, long j2);

    public static final native double vx_evt_participant_updated_t_energy_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_energy_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, double d);

    public static final native int vx_evt_participant_updated_t_get_diagnostic_states_item(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, int i);

    public static final native int vx_evt_participant_updated_t_is_moderator_muted_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_is_moderator_muted_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, int i);

    public static final native int vx_evt_participant_updated_t_is_moderator_text_muted_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_is_moderator_text_muted_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, int i);

    public static final native int vx_evt_participant_updated_t_is_muted_for_me_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_is_muted_for_me_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, int i);

    public static final native int vx_evt_participant_updated_t_is_speaking_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_is_speaking_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, int i);

    public static final native int vx_evt_participant_updated_t_is_text_muted_for_me_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_is_text_muted_for_me_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, int i);

    public static final native String vx_evt_participant_updated_t_participant_uri_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_participant_uri_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, String str);

    public static final native String vx_evt_participant_updated_t_session_handle_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_session_handle_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, String str);

    public static final native String vx_evt_participant_updated_t_sessiongroup_handle_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_sessiongroup_handle_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, String str);

    public static final native int vx_evt_participant_updated_t_type_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_type_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, int i);

    public static final native int vx_evt_participant_updated_t_volume_get(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar);

    public static final native void vx_evt_participant_updated_t_volume_set(long j, vx_evt_participant_updated_t vx_evt_participant_updated_tVar, int i);

    public static final native String vx_evt_server_app_data_t_account_handle_get(long j, vx_evt_server_app_data_t vx_evt_server_app_data_tVar);

    public static final native void vx_evt_server_app_data_t_account_handle_set(long j, vx_evt_server_app_data_t vx_evt_server_app_data_tVar, String str);

    public static final native long vx_evt_server_app_data_t_base_get(long j, vx_evt_server_app_data_t vx_evt_server_app_data_tVar);

    public static final native void vx_evt_server_app_data_t_base_set(long j, vx_evt_server_app_data_t vx_evt_server_app_data_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_server_app_data_t_content_get(long j, vx_evt_server_app_data_t vx_evt_server_app_data_tVar);

    public static final native void vx_evt_server_app_data_t_content_set(long j, vx_evt_server_app_data_t vx_evt_server_app_data_tVar, String str);

    public static final native String vx_evt_server_app_data_t_content_type_get(long j, vx_evt_server_app_data_t vx_evt_server_app_data_tVar);

    public static final native void vx_evt_server_app_data_t_content_type_set(long j, vx_evt_server_app_data_t vx_evt_server_app_data_tVar, String str);

    public static final native String vx_evt_session_added_t_alias_username_get(long j, vx_evt_session_added_t vx_evt_session_added_tVar);

    public static final native void vx_evt_session_added_t_alias_username_set(long j, vx_evt_session_added_t vx_evt_session_added_tVar, String str);

    public static final native String vx_evt_session_added_t_application_get(long j, vx_evt_session_added_t vx_evt_session_added_tVar);

    public static final native void vx_evt_session_added_t_application_set(long j, vx_evt_session_added_t vx_evt_session_added_tVar, String str);

    public static final native long vx_evt_session_added_t_base_get(long j, vx_evt_session_added_t vx_evt_session_added_tVar);

    public static final native void vx_evt_session_added_t_base_set(long j, vx_evt_session_added_t vx_evt_session_added_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_session_added_t_channel_name_get(long j, vx_evt_session_added_t vx_evt_session_added_tVar);

    public static final native void vx_evt_session_added_t_channel_name_set(long j, vx_evt_session_added_t vx_evt_session_added_tVar, String str);

    public static final native String vx_evt_session_added_t_displayname_get(long j, vx_evt_session_added_t vx_evt_session_added_tVar);

    public static final native void vx_evt_session_added_t_displayname_set(long j, vx_evt_session_added_t vx_evt_session_added_tVar, String str);

    public static final native int vx_evt_session_added_t_incoming_get(long j, vx_evt_session_added_t vx_evt_session_added_tVar);

    public static final native void vx_evt_session_added_t_incoming_set(long j, vx_evt_session_added_t vx_evt_session_added_tVar, int i);

    public static final native int vx_evt_session_added_t_is_channel_get(long j, vx_evt_session_added_t vx_evt_session_added_tVar);

    public static final native void vx_evt_session_added_t_is_channel_set(long j, vx_evt_session_added_t vx_evt_session_added_tVar, int i);

    public static final native String vx_evt_session_added_t_session_handle_get(long j, vx_evt_session_added_t vx_evt_session_added_tVar);

    public static final native void vx_evt_session_added_t_session_handle_set(long j, vx_evt_session_added_t vx_evt_session_added_tVar, String str);

    public static final native String vx_evt_session_added_t_sessiongroup_handle_get(long j, vx_evt_session_added_t vx_evt_session_added_tVar);

    public static final native void vx_evt_session_added_t_sessiongroup_handle_set(long j, vx_evt_session_added_t vx_evt_session_added_tVar, String str);

    public static final native String vx_evt_session_added_t_uri_get(long j, vx_evt_session_added_t vx_evt_session_added_tVar);

    public static final native void vx_evt_session_added_t_uri_set(long j, vx_evt_session_added_t vx_evt_session_added_tVar, String str);

    public static final native long vx_evt_session_notification_t_base_get(long j, vx_evt_session_notification_t vx_evt_session_notification_tVar);

    public static final native void vx_evt_session_notification_t_base_set(long j, vx_evt_session_notification_t vx_evt_session_notification_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native int vx_evt_session_notification_t_notification_type_get(long j, vx_evt_session_notification_t vx_evt_session_notification_tVar);

    public static final native void vx_evt_session_notification_t_notification_type_set(long j, vx_evt_session_notification_t vx_evt_session_notification_tVar, int i);

    public static final native String vx_evt_session_notification_t_participant_uri_get(long j, vx_evt_session_notification_t vx_evt_session_notification_tVar);

    public static final native void vx_evt_session_notification_t_participant_uri_set(long j, vx_evt_session_notification_t vx_evt_session_notification_tVar, String str);

    public static final native String vx_evt_session_notification_t_session_handle_get(long j, vx_evt_session_notification_t vx_evt_session_notification_tVar);

    public static final native void vx_evt_session_notification_t_session_handle_set(long j, vx_evt_session_notification_t vx_evt_session_notification_tVar, String str);

    public static final native int vx_evt_session_notification_t_state_get(long j, vx_evt_session_notification_t vx_evt_session_notification_tVar);

    public static final native void vx_evt_session_notification_t_state_set(long j, vx_evt_session_notification_t vx_evt_session_notification_tVar, int i);

    public static final native long vx_evt_session_removed_t_base_get(long j, vx_evt_session_removed_t vx_evt_session_removed_tVar);

    public static final native void vx_evt_session_removed_t_base_set(long j, vx_evt_session_removed_t vx_evt_session_removed_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_session_removed_t_session_handle_get(long j, vx_evt_session_removed_t vx_evt_session_removed_tVar);

    public static final native void vx_evt_session_removed_t_session_handle_set(long j, vx_evt_session_removed_t vx_evt_session_removed_tVar, String str);

    public static final native String vx_evt_session_removed_t_sessiongroup_handle_get(long j, vx_evt_session_removed_t vx_evt_session_removed_tVar);

    public static final native void vx_evt_session_removed_t_sessiongroup_handle_set(long j, vx_evt_session_removed_t vx_evt_session_removed_tVar, String str);

    public static final native String vx_evt_session_removed_t_uri_get(long j, vx_evt_session_removed_t vx_evt_session_removed_tVar);

    public static final native void vx_evt_session_removed_t_uri_set(long j, vx_evt_session_removed_t vx_evt_session_removed_tVar, String str);

    public static final native long vx_evt_session_updated_t_base_get(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar);

    public static final native void vx_evt_session_updated_t_base_set(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native double vx_evt_session_updated_t_get_speaker_position_item(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar, int i);

    public static final native int vx_evt_session_updated_t_is_ad_playing_get(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar);

    public static final native void vx_evt_session_updated_t_is_ad_playing_set(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar, int i);

    public static final native int vx_evt_session_updated_t_is_focused_get(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar);

    public static final native void vx_evt_session_updated_t_is_focused_set(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar, int i);

    public static final native int vx_evt_session_updated_t_is_muted_get(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar);

    public static final native void vx_evt_session_updated_t_is_muted_set(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar, int i);

    public static final native int vx_evt_session_updated_t_is_text_muted_get(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar);

    public static final native void vx_evt_session_updated_t_is_text_muted_set(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar, int i);

    public static final native int vx_evt_session_updated_t_session_font_id_get(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar);

    public static final native void vx_evt_session_updated_t_session_font_id_set(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar, int i);

    public static final native String vx_evt_session_updated_t_session_handle_get(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar);

    public static final native void vx_evt_session_updated_t_session_handle_set(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar, String str);

    public static final native String vx_evt_session_updated_t_sessiongroup_handle_get(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar);

    public static final native void vx_evt_session_updated_t_sessiongroup_handle_set(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar, String str);

    public static final native long vx_evt_session_updated_t_speaker_position_get(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar);

    public static final native void vx_evt_session_updated_t_speaker_position_set(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar, long j2);

    public static final native int vx_evt_session_updated_t_transmit_enabled_get(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar);

    public static final native void vx_evt_session_updated_t_transmit_enabled_set(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar, int i);

    public static final native String vx_evt_session_updated_t_uri_get(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar);

    public static final native void vx_evt_session_updated_t_uri_set(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar, String str);

    public static final native int vx_evt_session_updated_t_volume_get(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar);

    public static final native void vx_evt_session_updated_t_volume_set(long j, vx_evt_session_updated_t vx_evt_session_updated_tVar, int i);

    public static final native String vx_evt_sessiongroup_added_t_account_handle_get(long j, vx_evt_sessiongroup_added_t vx_evt_sessiongroup_added_tVar);

    public static final native void vx_evt_sessiongroup_added_t_account_handle_set(long j, vx_evt_sessiongroup_added_t vx_evt_sessiongroup_added_tVar, String str);

    public static final native String vx_evt_sessiongroup_added_t_alias_username_get(long j, vx_evt_sessiongroup_added_t vx_evt_sessiongroup_added_tVar);

    public static final native void vx_evt_sessiongroup_added_t_alias_username_set(long j, vx_evt_sessiongroup_added_t vx_evt_sessiongroup_added_tVar, String str);

    public static final native long vx_evt_sessiongroup_added_t_base_get(long j, vx_evt_sessiongroup_added_t vx_evt_sessiongroup_added_tVar);

    public static final native void vx_evt_sessiongroup_added_t_base_set(long j, vx_evt_sessiongroup_added_t vx_evt_sessiongroup_added_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_sessiongroup_added_t_sessiongroup_handle_get(long j, vx_evt_sessiongroup_added_t vx_evt_sessiongroup_added_tVar);

    public static final native void vx_evt_sessiongroup_added_t_sessiongroup_handle_set(long j, vx_evt_sessiongroup_added_t vx_evt_sessiongroup_added_tVar, String str);

    public static final native int vx_evt_sessiongroup_added_t_type_get(long j, vx_evt_sessiongroup_added_t vx_evt_sessiongroup_added_tVar);

    public static final native void vx_evt_sessiongroup_added_t_type_set(long j, vx_evt_sessiongroup_added_t vx_evt_sessiongroup_added_tVar, int i);

    public static final native long vx_evt_sessiongroup_playback_frame_played_t_base_get(long j, vx_evt_sessiongroup_playback_frame_played_t vx_evt_sessiongroup_playback_frame_played_tVar);

    public static final native void vx_evt_sessiongroup_playback_frame_played_t_base_set(long j, vx_evt_sessiongroup_playback_frame_played_t vx_evt_sessiongroup_playback_frame_played_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native int vx_evt_sessiongroup_playback_frame_played_t_current_frame_get(long j, vx_evt_sessiongroup_playback_frame_played_t vx_evt_sessiongroup_playback_frame_played_tVar);

    public static final native void vx_evt_sessiongroup_playback_frame_played_t_current_frame_set(long j, vx_evt_sessiongroup_playback_frame_played_t vx_evt_sessiongroup_playback_frame_played_tVar, int i);

    public static final native int vx_evt_sessiongroup_playback_frame_played_t_first_frame_get(long j, vx_evt_sessiongroup_playback_frame_played_t vx_evt_sessiongroup_playback_frame_played_tVar);

    public static final native void vx_evt_sessiongroup_playback_frame_played_t_first_frame_set(long j, vx_evt_sessiongroup_playback_frame_played_t vx_evt_sessiongroup_playback_frame_played_tVar, int i);

    public static final native String vx_evt_sessiongroup_playback_frame_played_t_sessiongroup_handle_get(long j, vx_evt_sessiongroup_playback_frame_played_t vx_evt_sessiongroup_playback_frame_played_tVar);

    public static final native void vx_evt_sessiongroup_playback_frame_played_t_sessiongroup_handle_set(long j, vx_evt_sessiongroup_playback_frame_played_t vx_evt_sessiongroup_playback_frame_played_tVar, String str);

    public static final native int vx_evt_sessiongroup_playback_frame_played_t_total_frames_get(long j, vx_evt_sessiongroup_playback_frame_played_t vx_evt_sessiongroup_playback_frame_played_tVar);

    public static final native void vx_evt_sessiongroup_playback_frame_played_t_total_frames_set(long j, vx_evt_sessiongroup_playback_frame_played_t vx_evt_sessiongroup_playback_frame_played_tVar, int i);

    public static final native long vx_evt_sessiongroup_removed_t_base_get(long j, vx_evt_sessiongroup_removed_t vx_evt_sessiongroup_removed_tVar);

    public static final native void vx_evt_sessiongroup_removed_t_base_set(long j, vx_evt_sessiongroup_removed_t vx_evt_sessiongroup_removed_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_sessiongroup_removed_t_sessiongroup_handle_get(long j, vx_evt_sessiongroup_removed_t vx_evt_sessiongroup_removed_tVar);

    public static final native void vx_evt_sessiongroup_removed_t_sessiongroup_handle_set(long j, vx_evt_sessiongroup_removed_t vx_evt_sessiongroup_removed_tVar, String str);

    public static final native long vx_evt_sessiongroup_updated_t_base_get(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar);

    public static final native void vx_evt_sessiongroup_updated_t_base_set(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native int vx_evt_sessiongroup_updated_t_current_playback_mode_get(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar);

    public static final native void vx_evt_sessiongroup_updated_t_current_playback_mode_set(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar, int i);

    public static final native double vx_evt_sessiongroup_updated_t_current_playback_speed_get(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar);

    public static final native void vx_evt_sessiongroup_updated_t_current_playback_speed_set(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar, double d);

    public static final native String vx_evt_sessiongroup_updated_t_current_recording_filename_get(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar);

    public static final native void vx_evt_sessiongroup_updated_t_current_recording_filename_set(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar, String str);

    public static final native long vx_evt_sessiongroup_updated_t_first_frame_timestamp_us_get(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar);

    public static final native void vx_evt_sessiongroup_updated_t_first_frame_timestamp_us_set(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar, long j2);

    public static final native int vx_evt_sessiongroup_updated_t_first_loop_frame_get(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar);

    public static final native void vx_evt_sessiongroup_updated_t_first_loop_frame_set(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar, int i);

    public static final native int vx_evt_sessiongroup_updated_t_in_delayed_playback_get(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar);

    public static final native void vx_evt_sessiongroup_updated_t_in_delayed_playback_set(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar, int i);

    public static final native int vx_evt_sessiongroup_updated_t_last_loop_frame_played_get(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar);

    public static final native void vx_evt_sessiongroup_updated_t_last_loop_frame_played_set(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar, int i);

    public static final native int vx_evt_sessiongroup_updated_t_loop_buffer_capacity_get(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar);

    public static final native void vx_evt_sessiongroup_updated_t_loop_buffer_capacity_set(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar, int i);

    public static final native int vx_evt_sessiongroup_updated_t_playback_paused_get(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar);

    public static final native void vx_evt_sessiongroup_updated_t_playback_paused_set(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar, int i);

    public static final native String vx_evt_sessiongroup_updated_t_sessiongroup_handle_get(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar);

    public static final native void vx_evt_sessiongroup_updated_t_sessiongroup_handle_set(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar, String str);

    public static final native int vx_evt_sessiongroup_updated_t_total_loop_frames_captured_get(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar);

    public static final native void vx_evt_sessiongroup_updated_t_total_loop_frames_captured_set(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar, int i);

    public static final native int vx_evt_sessiongroup_updated_t_total_recorded_frames_get(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar);

    public static final native void vx_evt_sessiongroup_updated_t_total_recorded_frames_set(long j, vx_evt_sessiongroup_updated_t vx_evt_sessiongroup_updated_tVar, int i);

    public static final native String vx_evt_subscription_t_account_handle_get(long j, vx_evt_subscription_t vx_evt_subscription_tVar);

    public static final native void vx_evt_subscription_t_account_handle_set(long j, vx_evt_subscription_t vx_evt_subscription_tVar, String str);

    public static final native String vx_evt_subscription_t_application_get(long j, vx_evt_subscription_t vx_evt_subscription_tVar);

    public static final native void vx_evt_subscription_t_application_set(long j, vx_evt_subscription_t vx_evt_subscription_tVar, String str);

    public static final native long vx_evt_subscription_t_base_get(long j, vx_evt_subscription_t vx_evt_subscription_tVar);

    public static final native void vx_evt_subscription_t_base_set(long j, vx_evt_subscription_t vx_evt_subscription_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_subscription_t_buddy_uri_get(long j, vx_evt_subscription_t vx_evt_subscription_tVar);

    public static final native void vx_evt_subscription_t_buddy_uri_set(long j, vx_evt_subscription_t vx_evt_subscription_tVar, String str);

    public static final native String vx_evt_subscription_t_displayname_get(long j, vx_evt_subscription_t vx_evt_subscription_tVar);

    public static final native void vx_evt_subscription_t_displayname_set(long j, vx_evt_subscription_t vx_evt_subscription_tVar, String str);

    public static final native String vx_evt_subscription_t_message_get(long j, vx_evt_subscription_t vx_evt_subscription_tVar);

    public static final native void vx_evt_subscription_t_message_set(long j, vx_evt_subscription_t vx_evt_subscription_tVar, String str);

    public static final native String vx_evt_subscription_t_subscription_handle_get(long j, vx_evt_subscription_t vx_evt_subscription_tVar);

    public static final native void vx_evt_subscription_t_subscription_handle_set(long j, vx_evt_subscription_t vx_evt_subscription_tVar, String str);

    public static final native int vx_evt_subscription_t_subscription_type_get(long j, vx_evt_subscription_t vx_evt_subscription_tVar);

    public static final native void vx_evt_subscription_t_subscription_type_set(long j, vx_evt_subscription_t vx_evt_subscription_tVar, int i);

    public static final native long vx_evt_text_stream_updated_t_base_get(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar);

    public static final native void vx_evt_text_stream_updated_t_base_set(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native int vx_evt_text_stream_updated_t_enabled_get(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar);

    public static final native void vx_evt_text_stream_updated_t_enabled_set(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar, int i);

    public static final native int vx_evt_text_stream_updated_t_incoming_get(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar);

    public static final native void vx_evt_text_stream_updated_t_incoming_set(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar, int i);

    public static final native String vx_evt_text_stream_updated_t_session_handle_get(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar);

    public static final native void vx_evt_text_stream_updated_t_session_handle_set(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar, String str);

    public static final native String vx_evt_text_stream_updated_t_sessiongroup_handle_get(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar);

    public static final native void vx_evt_text_stream_updated_t_sessiongroup_handle_set(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar, String str);

    public static final native int vx_evt_text_stream_updated_t_state_get(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar);

    public static final native void vx_evt_text_stream_updated_t_state_set(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar, int i);

    public static final native int vx_evt_text_stream_updated_t_status_code_get(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar);

    public static final native void vx_evt_text_stream_updated_t_status_code_set(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar, int i);

    public static final native String vx_evt_text_stream_updated_t_status_string_get(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar);

    public static final native void vx_evt_text_stream_updated_t_status_string_set(long j, vx_evt_text_stream_updated_t vx_evt_text_stream_updated_tVar, String str);

    public static final native String vx_evt_user_app_data_t_account_handle_get(long j, vx_evt_user_app_data_t vx_evt_user_app_data_tVar);

    public static final native void vx_evt_user_app_data_t_account_handle_set(long j, vx_evt_user_app_data_t vx_evt_user_app_data_tVar, String str);

    public static final native long vx_evt_user_app_data_t_base_get(long j, vx_evt_user_app_data_t vx_evt_user_app_data_tVar);

    public static final native void vx_evt_user_app_data_t_base_set(long j, vx_evt_user_app_data_t vx_evt_user_app_data_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native String vx_evt_user_app_data_t_content_get(long j, vx_evt_user_app_data_t vx_evt_user_app_data_tVar);

    public static final native void vx_evt_user_app_data_t_content_set(long j, vx_evt_user_app_data_t vx_evt_user_app_data_tVar, String str);

    public static final native String vx_evt_user_app_data_t_content_type_get(long j, vx_evt_user_app_data_t vx_evt_user_app_data_tVar);

    public static final native void vx_evt_user_app_data_t_content_type_set(long j, vx_evt_user_app_data_t vx_evt_user_app_data_tVar, String str);

    public static final native String vx_evt_user_app_data_t_from_uri_get(long j, vx_evt_user_app_data_t vx_evt_user_app_data_tVar);

    public static final native void vx_evt_user_app_data_t_from_uri_set(long j, vx_evt_user_app_data_t vx_evt_user_app_data_tVar, String str);

    public static final native long vx_evt_voice_service_connection_state_changed_t_base_get(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar);

    public static final native void vx_evt_voice_service_connection_state_changed_t_base_set(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar, long j2, vx_evt_base_t vx_evt_base_tVar);

    public static final native int vx_evt_voice_service_connection_state_changed_t_connected_get(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar);

    public static final native void vx_evt_voice_service_connection_state_changed_t_connected_set(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar, int i);

    public static final native String vx_evt_voice_service_connection_state_changed_t_data_directory_get(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar);

    public static final native void vx_evt_voice_service_connection_state_changed_t_data_directory_set(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar, String str);

    public static final native int vx_evt_voice_service_connection_state_changed_t_network_is_down_get(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar);

    public static final native void vx_evt_voice_service_connection_state_changed_t_network_is_down_set(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar, int i);

    public static final native int vx_evt_voice_service_connection_state_changed_t_network_test_completed_get(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar);

    public static final native void vx_evt_voice_service_connection_state_changed_t_network_test_completed_set(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar, int i);

    public static final native int vx_evt_voice_service_connection_state_changed_t_network_test_run_get(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar);

    public static final native void vx_evt_voice_service_connection_state_changed_t_network_test_run_set(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar, int i);

    public static final native int vx_evt_voice_service_connection_state_changed_t_network_test_state_get(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar);

    public static final native void vx_evt_voice_service_connection_state_changed_t_network_test_state_set(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar, int i);

    public static final native String vx_evt_voice_service_connection_state_changed_t_platform_get(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar);

    public static final native void vx_evt_voice_service_connection_state_changed_t_platform_set(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar, String str);

    public static final native String vx_evt_voice_service_connection_state_changed_t_version_get(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar);

    public static final native void vx_evt_voice_service_connection_state_changed_t_version_set(long j, vx_evt_voice_service_connection_state_changed_t vx_evt_voice_service_connection_state_changed_tVar, String str);

    public static final native int vx_export_audioBuffer_to_wav_file(long j, String str);

    public static final native int vx_export_vxr_expanded(String str, String str2, long j, long j2);

    public static final native int vx_export_vxr_mixed(String str, String str2, long j, long j2);

    public static final native void vx_free(String str);

    public static final native void vx_free_audioBuffer(long j);

    public static final native int vx_free_sdk_handle(long j);

    public static final native String vx_generic_credentials_admin_password_get(long j, vx_generic_credentials vx_generic_credentialsVar);

    public static final native void vx_generic_credentials_admin_password_set(long j, vx_generic_credentials vx_generic_credentialsVar, String str);

    public static final native String vx_generic_credentials_admin_username_get(long j, vx_generic_credentials vx_generic_credentialsVar);

    public static final native void vx_generic_credentials_admin_username_set(long j, vx_generic_credentials vx_generic_credentialsVar, String str);

    public static final native String vx_generic_credentials_grant_document_get(long j, vx_generic_credentials vx_generic_credentialsVar);

    public static final native void vx_generic_credentials_grant_document_set(long j, vx_generic_credentials vx_generic_credentialsVar, String str);

    public static final native String vx_generic_credentials_server_url_get(long j, vx_generic_credentials vx_generic_credentialsVar);

    public static final native void vx_generic_credentials_server_url_set(long j, vx_generic_credentials vx_generic_credentialsVar, String str);

    public static final native double vx_get_audioBuffer_duration(long j);

    public static final native int vx_get_crash_dump_count();

    public static final native int vx_get_crash_dump_generation();

    public static final native long vx_get_crash_dump_timestamp(int i);

    public static final native int vx_get_default_config(long j, vx_sdk_config_t vx_sdk_config_tVar);

    public static final native String vx_get_error_string(int i);

    public static final native int vx_get_message(long j);

    public static final native int vx_get_message_type(String str);

    public static final native int vx_get_preferred_codec(long j);

    public static final native String vx_get_sdk_version_info();

    public static final native int vx_get_system_stats(long j, vx_system_stats_t vx_system_stats_tVar);

    public static final native BigInteger vx_get_time_ms();

    public static final native void vx_group_create(long j);

    public static final native void vx_group_free(long j, vx_group_t vx_group_tVar);

    public static final native void vx_group_list_create(int i, long j);

    public static final native void vx_group_list_free(long j, int i);

    public static final native String vx_group_t_group_data_get(long j, vx_group_t vx_group_tVar);

    public static final native void vx_group_t_group_data_set(long j, vx_group_t vx_group_tVar, String str);

    public static final native int vx_group_t_group_id_get(long j, vx_group_t vx_group_tVar);

    public static final native void vx_group_t_group_id_set(long j, vx_group_t vx_group_tVar, int i);

    public static final native String vx_group_t_group_name_get(long j, vx_group_t vx_group_tVar);

    public static final native void vx_group_t_group_name_set(long j, vx_group_t vx_group_tVar, String str);

    public static final native int vx_initialize();

    public static final native int vx_initialize2(long j, vx_sdk_config_t vx_sdk_config_tVar);

    public static final native int vx_issue_request(long j, vx_req_base_t vx_req_base_tVar);

    public static final native long vx_message_base_t2vx_evt_account_login_state_change_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_aux_audio_properties_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_buddy_and_group_list_changed_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_buddy_changed_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_buddy_group_changed_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_buddy_presence_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_idle_state_changed_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_keyboard_mouse_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_media_completion_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_media_stream_updated_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_message_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_network_message_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_participant_added_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_participant_removed_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_participant_updated_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_server_app_data_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_session_added_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_session_notification_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_session_removed_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_session_updated_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_sessiongroup_added_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_sessiongroup_playback_frame_played_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_sessiongroup_removed_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_sessiongroup_updated_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_subscription_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_text_stream_updated_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_user_app_data_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_evt_voice_service_connection_state_changed_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_anonymous_login_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_authtoken_login_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_buddy_delete_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_buddy_search_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_buddy_set_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_buddygroup_delete_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_buddygroup_set_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_add_acl_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_add_moderator_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_change_owner_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_create_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_delete_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_favorite_delete_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_favorite_group_delete_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_favorite_group_set_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_favorite_set_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_favorites_get_list_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_get_acl_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_get_info_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_get_moderators_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_get_participants_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_remove_acl_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_remove_moderator_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_search_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_channel_update_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_create_auto_accept_rule_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_create_block_rule_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_delete_auto_accept_rule_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_delete_block_rule_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_get_account_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_get_session_fonts_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_get_template_fonts_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_list_auto_accept_rules_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_list_block_rules_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_list_buddies_and_groups_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_login_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_logout_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_post_crash_dump_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_send_message_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_send_sms_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_send_subscription_reply_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_send_user_app_data_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_set_login_properties_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_set_presence_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_update_account_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_account_web_call_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_capture_audio_start_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_capture_audio_stop_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_connectivity_info_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_create_account_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_deactivate_account_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_get_capture_devices_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_get_mic_level_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_get_render_devices_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_get_speaker_level_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_get_vad_properties_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_global_monitor_keyboard_mouse_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_play_audio_buffer_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_reactivate_account_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_render_audio_modify_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_render_audio_start_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_render_audio_stop_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_reset_password_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_set_capture_device_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_set_idle_timeout_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_set_mic_level_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_set_render_device_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_set_speaker_level_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_set_vad_properties_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_aux_start_buffer_capture_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_channel_ban_user_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_channel_get_banned_users_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_channel_kick_user_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_channel_mute_all_users_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_channel_mute_user_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_channel_set_lock_mode_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_connector_create_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_connector_get_local_audio_info_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_connector_initiate_shutdown_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_connector_mute_local_mic_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_connector_mute_local_speaker_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_connector_set_local_mic_volume_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_connector_set_local_speaker_volume_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_channel_invite_user_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_create_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_media_connect_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_media_disconnect_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_mute_local_speaker_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_send_dtmf_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_send_message_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_send_notification_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_set_3d_position_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_set_local_speaker_volume_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_set_participant_mute_for_me_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_set_participant_volume_for_me_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_set_voice_font_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_terminate_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_text_connect_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_session_text_disconnect_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_add_session_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_control_audio_injection_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_control_playback_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_control_recording_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_create_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_get_stats_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_remove_session_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_reset_focus_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_set_focus_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_set_playback_options_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_set_session_3d_position_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_set_tx_all_sessions_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_set_tx_no_session_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_set_tx_session_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_terminate_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_req_sessiongroup_unset_focus_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_anonymous_login_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_authtoken_login_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_buddy_delete_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_buddy_search_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_buddy_set_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_buddygroup_delete_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_buddygroup_set_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_add_acl_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_add_moderator_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_change_owner_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_create_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_delete_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_favorite_delete_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_favorite_group_delete_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_favorite_group_set_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_favorite_set_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_favorites_get_list_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_get_acl_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_get_info_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_get_moderators_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_get_participants_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_remove_acl_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_remove_moderator_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_search_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_channel_update_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_create_auto_accept_rule_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_create_block_rule_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_delete_auto_accept_rule_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_delete_block_rule_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_get_account_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_get_session_fonts_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_get_template_fonts_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_list_auto_accept_rules_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_list_block_rules_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_list_buddies_and_groups_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_login_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_logout_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_post_crash_dump_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_send_message_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_send_sms_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_send_subscription_reply_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_send_user_app_data_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_set_login_properties_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_set_presence_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_update_account_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_account_web_call_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_capture_audio_start_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_capture_audio_stop_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_connectivity_info_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_create_account_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_deactivate_account_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_diagnostic_state_dump_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_get_capture_devices_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_get_mic_level_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_get_render_devices_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_get_speaker_level_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_get_vad_properties_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_global_monitor_keyboard_mouse_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_play_audio_buffer_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_reactivate_account_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_render_audio_modify_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_render_audio_start_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_render_audio_stop_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_reset_password_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_set_capture_device_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_set_idle_timeout_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_set_mic_level_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_set_render_device_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_set_speaker_level_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_set_vad_properties_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_aux_start_buffer_capture_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_channel_ban_user_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_channel_get_banned_users_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_channel_kick_user_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_channel_mute_all_users_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_channel_mute_user_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_channel_set_lock_mode_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_connector_create_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_connector_get_local_audio_info_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_connector_initiate_shutdown_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_connector_mute_local_mic_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_connector_mute_local_speaker_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_connector_set_local_mic_volume_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_connector_set_local_speaker_volume_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_channel_invite_user_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_create_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_media_connect_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_media_disconnect_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_mute_local_speaker_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_send_dtmf_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_send_message_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_send_notification_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_set_3d_position_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_set_local_speaker_volume_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_set_participant_mute_for_me_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_set_participant_volume_for_me_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_set_voice_font_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_terminate_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_text_connect_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_session_text_disconnect_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_add_session_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_control_audio_injection_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_control_playback_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_control_recording_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_create_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_get_stats_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_remove_session_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_reset_focus_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_set_focus_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_set_playback_options_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_set_session_3d_position_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_set_tx_all_sessions_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_set_tx_no_session_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_set_tx_session_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_terminate_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_message_base_t2vx_resp_sessiongroup_unset_focus_t(long j, vx_message_base_t vx_message_base_tVar);

    public static final native BigInteger vx_message_base_t_create_time_ms_get(long j, vx_message_base_t vx_message_base_tVar);

    public static final native void vx_message_base_t_create_time_ms_set(long j, vx_message_base_t vx_message_base_tVar, BigInteger bigInteger);

    public static final native BigInteger vx_message_base_t_last_step_ms_get(long j, vx_message_base_t vx_message_base_tVar);

    public static final native void vx_message_base_t_last_step_ms_set(long j, vx_message_base_t vx_message_base_tVar, BigInteger bigInteger);

    public static final native long vx_message_base_t_sdk_handle_get(long j, vx_message_base_t vx_message_base_tVar);

    public static final native void vx_message_base_t_sdk_handle_set(long j, vx_message_base_t vx_message_base_tVar, long j2);

    public static final native int vx_message_base_t_type_get(long j, vx_message_base_t vx_message_base_tVar);

    public static final native void vx_message_base_t_type_set(long j, vx_message_base_t vx_message_base_tVar, int i);

    public static final native void vx_name_value_pair_create(long j);

    public static final native void vx_name_value_pair_free(long j, vx_name_value_pair_t vx_name_value_pair_tVar);

    public static final native String vx_name_value_pair_t_name_get(long j, vx_name_value_pair_t vx_name_value_pair_tVar);

    public static final native void vx_name_value_pair_t_name_set(long j, vx_name_value_pair_t vx_name_value_pair_tVar, String str);

    public static final native String vx_name_value_pair_t_value_get(long j, vx_name_value_pair_t vx_name_value_pair_tVar);

    public static final native void vx_name_value_pair_t_value_set(long j, vx_name_value_pair_t vx_name_value_pair_tVar, String str);

    public static final native void vx_name_value_pairs_create(int i, long j);

    public static final native void vx_name_value_pairs_free(long j, int i);

    public static final native long vx_name_value_pairs_t_get_list_item(long j, int i);

    public static final native void vx_name_value_pairs_t_set_list_item(long j, int i, long j2, vx_name_value_pair_t vx_name_value_pair_tVar);

    public static final native void vx_on_application_exit();

    public static final native void vx_participant_create(long j);

    public static final native void vx_participant_free(long j, vx_participant_t vx_participant_tVar);

    public static final native void vx_participant_list_create(int i, long j);

    public static final native void vx_participant_list_free(long j, int i);

    public static final native int vx_participant_t_account_id_get(long j, vx_participant_t vx_participant_tVar);

    public static final native void vx_participant_t_account_id_set(long j, vx_participant_t vx_participant_tVar, int i);

    public static final native String vx_participant_t_display_name_get(long j, vx_participant_t vx_participant_tVar);

    public static final native void vx_participant_t_display_name_set(long j, vx_participant_t vx_participant_tVar, String str);

    public static final native String vx_participant_t_first_name_get(long j, vx_participant_t vx_participant_tVar);

    public static final native void vx_participant_t_first_name_set(long j, vx_participant_t vx_participant_tVar, String str);

    public static final native int vx_participant_t_is_moderator_get(long j, vx_participant_t vx_participant_tVar);

    public static final native int vx_participant_t_is_moderator_muted_get(long j, vx_participant_t vx_participant_tVar);

    public static final native void vx_participant_t_is_moderator_muted_set(long j, vx_participant_t vx_participant_tVar, int i);

    public static final native void vx_participant_t_is_moderator_set(long j, vx_participant_t vx_participant_tVar, int i);

    public static final native int vx_participant_t_is_moderator_text_muted_get(long j, vx_participant_t vx_participant_tVar);

    public static final native void vx_participant_t_is_moderator_text_muted_set(long j, vx_participant_t vx_participant_tVar, int i);

    public static final native int vx_participant_t_is_muted_for_me_get(long j, vx_participant_t vx_participant_tVar);

    public static final native void vx_participant_t_is_muted_for_me_set(long j, vx_participant_t vx_participant_tVar, int i);

    public static final native int vx_participant_t_is_owner_get(long j, vx_participant_t vx_participant_tVar);

    public static final native void vx_participant_t_is_owner_set(long j, vx_participant_t vx_participant_tVar, int i);

    public static final native String vx_participant_t_last_name_get(long j, vx_participant_t vx_participant_tVar);

    public static final native void vx_participant_t_last_name_set(long j, vx_participant_t vx_participant_tVar, String str);

    public static final native String vx_participant_t_uri_get(long j, vx_participant_t vx_participant_tVar);

    public static final native void vx_participant_t_uri_set(long j, vx_participant_t vx_participant_tVar, String str);

    public static final native String vx_participant_t_username_get(long j, vx_participant_t vx_participant_tVar);

    public static final native void vx_participant_t_username_set(long j, vx_participant_t vx_participant_tVar, String str);

    public static final native String vx_read_crash_dump(int i);

    public static final native void vx_recording_frame_create(long j);

    public static final native void vx_recording_frame_free(long j, vx_recording_frame_t vx_recording_frame_tVar);

    public static final native void vx_recording_frame_list_create(int i, long j);

    public static final native void vx_recording_frame_list_free(long j, int i);

    public static final native long vx_recording_frame_t_frame_data_get(long j, vx_recording_frame_t vx_recording_frame_tVar);

    public static final native void vx_recording_frame_t_frame_data_set(long j, vx_recording_frame_t vx_recording_frame_tVar, long j2);

    public static final native int vx_recording_frame_t_frame_size_get(long j, vx_recording_frame_t vx_recording_frame_tVar);

    public static final native void vx_recording_frame_t_frame_size_set(long j, vx_recording_frame_t vx_recording_frame_tVar, int i);

    public static final native int vx_recording_frame_t_frame_type_get(long j, vx_recording_frame_t vx_recording_frame_tVar);

    public static final native void vx_recording_frame_t_frame_type_set(long j, vx_recording_frame_t vx_recording_frame_tVar, int i);

    public static final native void vx_register_logging_initialization(int i, String str, String str2, String str3, int i2, long j);

    public static final native void vx_register_message_notification_handler(long j, long j2);

    public static final native void vx_req_account_anonymous_login_create(long j);

    public static final native String vx_req_account_anonymous_login_t_acct_mgmt_server_get(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar);

    public static final native void vx_req_account_anonymous_login_t_acct_mgmt_server_set(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar, String str);

    public static final native String vx_req_account_anonymous_login_t_application_override_get(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar);

    public static final native void vx_req_account_anonymous_login_t_application_override_set(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar, String str);

    public static final native String vx_req_account_anonymous_login_t_application_token_get(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar);

    public static final native void vx_req_account_anonymous_login_t_application_token_set(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar, String str);

    public static final native int vx_req_account_anonymous_login_t_autopost_crash_dumps_get(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar);

    public static final native void vx_req_account_anonymous_login_t_autopost_crash_dumps_set(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar, int i);

    public static final native long vx_req_account_anonymous_login_t_base_get(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar);

    public static final native void vx_req_account_anonymous_login_t_base_set(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_account_anonymous_login_t_buddy_management_mode_get(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar);

    public static final native void vx_req_account_anonymous_login_t_buddy_management_mode_set(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar, int i);

    public static final native String vx_req_account_anonymous_login_t_connector_handle_get(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar);

    public static final native void vx_req_account_anonymous_login_t_connector_handle_set(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar, String str);

    public static final native String vx_req_account_anonymous_login_t_displayname_get(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar);

    public static final native void vx_req_account_anonymous_login_t_displayname_set(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar, String str);

    public static final native int vx_req_account_anonymous_login_t_enable_buddies_and_presence_get(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar);

    public static final native void vx_req_account_anonymous_login_t_enable_buddies_and_presence_set(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar, int i);

    public static final native int vx_req_account_anonymous_login_t_participant_property_frequency_get(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar);

    public static final native void vx_req_account_anonymous_login_t_participant_property_frequency_set(long j, vx_req_account_anonymous_login_t vx_req_account_anonymous_login_tVar, int i);

    public static final native void vx_req_account_authtoken_login_create(long j);

    public static final native String vx_req_account_authtoken_login_t_acct_mgmt_server_get(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar);

    public static final native void vx_req_account_authtoken_login_t_acct_mgmt_server_set(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar, String str);

    public static final native int vx_req_account_authtoken_login_t_answer_mode_get(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar);

    public static final native void vx_req_account_authtoken_login_t_answer_mode_set(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar, int i);

    public static final native String vx_req_account_authtoken_login_t_application_override_get(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar);

    public static final native void vx_req_account_authtoken_login_t_application_override_set(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar, String str);

    public static final native String vx_req_account_authtoken_login_t_application_token_get(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar);

    public static final native void vx_req_account_authtoken_login_t_application_token_set(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar, String str);

    public static final native String vx_req_account_authtoken_login_t_authtoken_get(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar);

    public static final native void vx_req_account_authtoken_login_t_authtoken_set(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar, String str);

    public static final native int vx_req_account_authtoken_login_t_autopost_crash_dumps_get(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar);

    public static final native void vx_req_account_authtoken_login_t_autopost_crash_dumps_set(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar, int i);

    public static final native long vx_req_account_authtoken_login_t_base_get(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar);

    public static final native void vx_req_account_authtoken_login_t_base_set(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_account_authtoken_login_t_buddy_management_mode_get(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar);

    public static final native void vx_req_account_authtoken_login_t_buddy_management_mode_set(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar, int i);

    public static final native String vx_req_account_authtoken_login_t_connector_handle_get(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar);

    public static final native void vx_req_account_authtoken_login_t_connector_handle_set(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar, String str);

    public static final native int vx_req_account_authtoken_login_t_enable_buddies_and_presence_get(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar);

    public static final native void vx_req_account_authtoken_login_t_enable_buddies_and_presence_set(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar, int i);

    public static final native int vx_req_account_authtoken_login_t_enable_text_get(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar);

    public static final native void vx_req_account_authtoken_login_t_enable_text_set(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar, int i);

    public static final native int vx_req_account_authtoken_login_t_participant_property_frequency_get(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar);

    public static final native void vx_req_account_authtoken_login_t_participant_property_frequency_set(long j, vx_req_account_authtoken_login_t vx_req_account_authtoken_login_tVar, int i);

    public static final native void vx_req_account_buddy_delete_create(long j);

    public static final native String vx_req_account_buddy_delete_t_account_handle_get(long j, vx_req_account_buddy_delete_t vx_req_account_buddy_delete_tVar);

    public static final native void vx_req_account_buddy_delete_t_account_handle_set(long j, vx_req_account_buddy_delete_t vx_req_account_buddy_delete_tVar, String str);

    public static final native long vx_req_account_buddy_delete_t_base_get(long j, vx_req_account_buddy_delete_t vx_req_account_buddy_delete_tVar);

    public static final native void vx_req_account_buddy_delete_t_base_set(long j, vx_req_account_buddy_delete_t vx_req_account_buddy_delete_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_buddy_delete_t_buddy_uri_get(long j, vx_req_account_buddy_delete_t vx_req_account_buddy_delete_tVar);

    public static final native void vx_req_account_buddy_delete_t_buddy_uri_set(long j, vx_req_account_buddy_delete_t vx_req_account_buddy_delete_tVar, String str);

    public static final native void vx_req_account_buddy_search_create(long j);

    public static final native String vx_req_account_buddy_search_t_account_handle_get(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar);

    public static final native void vx_req_account_buddy_search_t_account_handle_set(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar, String str);

    public static final native long vx_req_account_buddy_search_t_base_get(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar);

    public static final native void vx_req_account_buddy_search_t_base_set(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_account_buddy_search_t_begins_with_get(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar);

    public static final native void vx_req_account_buddy_search_t_begins_with_set(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar, int i);

    public static final native String vx_req_account_buddy_search_t_buddy_display_name_get(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar);

    public static final native void vx_req_account_buddy_search_t_buddy_display_name_set(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar, String str);

    public static final native String vx_req_account_buddy_search_t_buddy_email_get(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar);

    public static final native void vx_req_account_buddy_search_t_buddy_email_set(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar, String str);

    public static final native String vx_req_account_buddy_search_t_buddy_first_name_get(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar);

    public static final native void vx_req_account_buddy_search_t_buddy_first_name_set(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar, String str);

    public static final native String vx_req_account_buddy_search_t_buddy_last_name_get(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar);

    public static final native void vx_req_account_buddy_search_t_buddy_last_name_set(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar, String str);

    public static final native String vx_req_account_buddy_search_t_buddy_user_name_get(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar);

    public static final native void vx_req_account_buddy_search_t_buddy_user_name_set(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar, String str);

    public static final native int vx_req_account_buddy_search_t_page_number_get(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar);

    public static final native void vx_req_account_buddy_search_t_page_number_set(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar, int i);

    public static final native int vx_req_account_buddy_search_t_page_size_get(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar);

    public static final native void vx_req_account_buddy_search_t_page_size_set(long j, vx_req_account_buddy_search_t vx_req_account_buddy_search_tVar, int i);

    public static final native void vx_req_account_buddy_set_create(long j);

    public static final native String vx_req_account_buddy_set_t_account_handle_get(long j, vx_req_account_buddy_set_t vx_req_account_buddy_set_tVar);

    public static final native void vx_req_account_buddy_set_t_account_handle_set(long j, vx_req_account_buddy_set_t vx_req_account_buddy_set_tVar, String str);

    public static final native long vx_req_account_buddy_set_t_base_get(long j, vx_req_account_buddy_set_t vx_req_account_buddy_set_tVar);

    public static final native void vx_req_account_buddy_set_t_base_set(long j, vx_req_account_buddy_set_t vx_req_account_buddy_set_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_buddy_set_t_buddy_data_get(long j, vx_req_account_buddy_set_t vx_req_account_buddy_set_tVar);

    public static final native void vx_req_account_buddy_set_t_buddy_data_set(long j, vx_req_account_buddy_set_t vx_req_account_buddy_set_tVar, String str);

    public static final native String vx_req_account_buddy_set_t_buddy_uri_get(long j, vx_req_account_buddy_set_t vx_req_account_buddy_set_tVar);

    public static final native void vx_req_account_buddy_set_t_buddy_uri_set(long j, vx_req_account_buddy_set_t vx_req_account_buddy_set_tVar, String str);

    public static final native String vx_req_account_buddy_set_t_display_name_get(long j, vx_req_account_buddy_set_t vx_req_account_buddy_set_tVar);

    public static final native void vx_req_account_buddy_set_t_display_name_set(long j, vx_req_account_buddy_set_t vx_req_account_buddy_set_tVar, String str);

    public static final native int vx_req_account_buddy_set_t_group_id_get(long j, vx_req_account_buddy_set_t vx_req_account_buddy_set_tVar);

    public static final native void vx_req_account_buddy_set_t_group_id_set(long j, vx_req_account_buddy_set_t vx_req_account_buddy_set_tVar, int i);

    public static final native String vx_req_account_buddy_set_t_message_get(long j, vx_req_account_buddy_set_t vx_req_account_buddy_set_tVar);

    public static final native void vx_req_account_buddy_set_t_message_set(long j, vx_req_account_buddy_set_t vx_req_account_buddy_set_tVar, String str);

    public static final native void vx_req_account_buddygroup_delete_create(long j);

    public static final native String vx_req_account_buddygroup_delete_t_account_handle_get(long j, vx_req_account_buddygroup_delete_t vx_req_account_buddygroup_delete_tVar);

    public static final native void vx_req_account_buddygroup_delete_t_account_handle_set(long j, vx_req_account_buddygroup_delete_t vx_req_account_buddygroup_delete_tVar, String str);

    public static final native long vx_req_account_buddygroup_delete_t_base_get(long j, vx_req_account_buddygroup_delete_t vx_req_account_buddygroup_delete_tVar);

    public static final native void vx_req_account_buddygroup_delete_t_base_set(long j, vx_req_account_buddygroup_delete_t vx_req_account_buddygroup_delete_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_account_buddygroup_delete_t_group_id_get(long j, vx_req_account_buddygroup_delete_t vx_req_account_buddygroup_delete_tVar);

    public static final native void vx_req_account_buddygroup_delete_t_group_id_set(long j, vx_req_account_buddygroup_delete_t vx_req_account_buddygroup_delete_tVar, int i);

    public static final native void vx_req_account_buddygroup_set_create(long j);

    public static final native String vx_req_account_buddygroup_set_t_account_handle_get(long j, vx_req_account_buddygroup_set_t vx_req_account_buddygroup_set_tVar);

    public static final native void vx_req_account_buddygroup_set_t_account_handle_set(long j, vx_req_account_buddygroup_set_t vx_req_account_buddygroup_set_tVar, String str);

    public static final native long vx_req_account_buddygroup_set_t_base_get(long j, vx_req_account_buddygroup_set_t vx_req_account_buddygroup_set_tVar);

    public static final native void vx_req_account_buddygroup_set_t_base_set(long j, vx_req_account_buddygroup_set_t vx_req_account_buddygroup_set_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_buddygroup_set_t_group_data_get(long j, vx_req_account_buddygroup_set_t vx_req_account_buddygroup_set_tVar);

    public static final native void vx_req_account_buddygroup_set_t_group_data_set(long j, vx_req_account_buddygroup_set_t vx_req_account_buddygroup_set_tVar, String str);

    public static final native int vx_req_account_buddygroup_set_t_group_id_get(long j, vx_req_account_buddygroup_set_t vx_req_account_buddygroup_set_tVar);

    public static final native void vx_req_account_buddygroup_set_t_group_id_set(long j, vx_req_account_buddygroup_set_t vx_req_account_buddygroup_set_tVar, int i);

    public static final native String vx_req_account_buddygroup_set_t_group_name_get(long j, vx_req_account_buddygroup_set_t vx_req_account_buddygroup_set_tVar);

    public static final native void vx_req_account_buddygroup_set_t_group_name_set(long j, vx_req_account_buddygroup_set_t vx_req_account_buddygroup_set_tVar, String str);

    public static final native void vx_req_account_channel_add_acl_create(long j);

    public static final native String vx_req_account_channel_add_acl_t_account_handle_get(long j, vx_req_account_channel_add_acl_t vx_req_account_channel_add_acl_tVar);

    public static final native void vx_req_account_channel_add_acl_t_account_handle_set(long j, vx_req_account_channel_add_acl_t vx_req_account_channel_add_acl_tVar, String str);

    public static final native String vx_req_account_channel_add_acl_t_acl_uri_get(long j, vx_req_account_channel_add_acl_t vx_req_account_channel_add_acl_tVar);

    public static final native void vx_req_account_channel_add_acl_t_acl_uri_set(long j, vx_req_account_channel_add_acl_t vx_req_account_channel_add_acl_tVar, String str);

    public static final native long vx_req_account_channel_add_acl_t_base_get(long j, vx_req_account_channel_add_acl_t vx_req_account_channel_add_acl_tVar);

    public static final native void vx_req_account_channel_add_acl_t_base_set(long j, vx_req_account_channel_add_acl_t vx_req_account_channel_add_acl_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_channel_add_acl_t_channel_uri_get(long j, vx_req_account_channel_add_acl_t vx_req_account_channel_add_acl_tVar);

    public static final native void vx_req_account_channel_add_acl_t_channel_uri_set(long j, vx_req_account_channel_add_acl_t vx_req_account_channel_add_acl_tVar, String str);

    public static final native void vx_req_account_channel_add_moderator_create(long j);

    public static final native String vx_req_account_channel_add_moderator_t_account_handle_get(long j, vx_req_account_channel_add_moderator_t vx_req_account_channel_add_moderator_tVar);

    public static final native void vx_req_account_channel_add_moderator_t_account_handle_set(long j, vx_req_account_channel_add_moderator_t vx_req_account_channel_add_moderator_tVar, String str);

    public static final native long vx_req_account_channel_add_moderator_t_base_get(long j, vx_req_account_channel_add_moderator_t vx_req_account_channel_add_moderator_tVar);

    public static final native void vx_req_account_channel_add_moderator_t_base_set(long j, vx_req_account_channel_add_moderator_t vx_req_account_channel_add_moderator_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_channel_add_moderator_t_channel_name_get(long j, vx_req_account_channel_add_moderator_t vx_req_account_channel_add_moderator_tVar);

    public static final native void vx_req_account_channel_add_moderator_t_channel_name_set(long j, vx_req_account_channel_add_moderator_t vx_req_account_channel_add_moderator_tVar, String str);

    public static final native String vx_req_account_channel_add_moderator_t_channel_uri_get(long j, vx_req_account_channel_add_moderator_t vx_req_account_channel_add_moderator_tVar);

    public static final native void vx_req_account_channel_add_moderator_t_channel_uri_set(long j, vx_req_account_channel_add_moderator_t vx_req_account_channel_add_moderator_tVar, String str);

    public static final native String vx_req_account_channel_add_moderator_t_moderator_uri_get(long j, vx_req_account_channel_add_moderator_t vx_req_account_channel_add_moderator_tVar);

    public static final native void vx_req_account_channel_add_moderator_t_moderator_uri_set(long j, vx_req_account_channel_add_moderator_t vx_req_account_channel_add_moderator_tVar, String str);

    public static final native void vx_req_account_channel_change_owner_create(long j);

    public static final native String vx_req_account_channel_change_owner_t_account_handle_get(long j, vx_req_account_channel_change_owner_t vx_req_account_channel_change_owner_tVar);

    public static final native void vx_req_account_channel_change_owner_t_account_handle_set(long j, vx_req_account_channel_change_owner_t vx_req_account_channel_change_owner_tVar, String str);

    public static final native long vx_req_account_channel_change_owner_t_base_get(long j, vx_req_account_channel_change_owner_t vx_req_account_channel_change_owner_tVar);

    public static final native void vx_req_account_channel_change_owner_t_base_set(long j, vx_req_account_channel_change_owner_t vx_req_account_channel_change_owner_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_channel_change_owner_t_channel_uri_get(long j, vx_req_account_channel_change_owner_t vx_req_account_channel_change_owner_tVar);

    public static final native void vx_req_account_channel_change_owner_t_channel_uri_set(long j, vx_req_account_channel_change_owner_t vx_req_account_channel_change_owner_tVar, String str);

    public static final native String vx_req_account_channel_change_owner_t_new_owner_uri_get(long j, vx_req_account_channel_change_owner_t vx_req_account_channel_change_owner_tVar);

    public static final native void vx_req_account_channel_change_owner_t_new_owner_uri_set(long j, vx_req_account_channel_change_owner_t vx_req_account_channel_change_owner_tVar, String str);

    public static final native void vx_req_account_channel_create_create(long j);

    public static final native String vx_req_account_channel_create_t_account_handle_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_account_handle_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, String str);

    public static final native long vx_req_account_channel_create_t_base_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_base_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_account_channel_create_t_capacity_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_capacity_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, int i);

    public static final native String vx_req_account_channel_create_t_channel_desc_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_channel_desc_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, String str);

    public static final native int vx_req_account_channel_create_t_channel_mode_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_channel_mode_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, int i);

    public static final native String vx_req_account_channel_create_t_channel_name_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_channel_name_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, String str);

    public static final native int vx_req_account_channel_create_t_channel_type_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_channel_type_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, int i);

    public static final native int vx_req_account_channel_create_t_clamping_dist_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_clamping_dist_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, int i);

    public static final native int vx_req_account_channel_create_t_dist_model_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_dist_model_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, int i);

    public static final native int vx_req_account_channel_create_t_encrypt_audio_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_encrypt_audio_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, int i);

    public static final native double vx_req_account_channel_create_t_max_gain_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_max_gain_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, double d);

    public static final native int vx_req_account_channel_create_t_max_participants_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_max_participants_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, int i);

    public static final native int vx_req_account_channel_create_t_max_range_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_max_range_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, int i);

    public static final native String vx_req_account_channel_create_t_protected_password_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_protected_password_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, String str);

    public static final native double vx_req_account_channel_create_t_roll_off_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_roll_off_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, double d);

    public static final native int vx_req_account_channel_create_t_set_persistent_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_set_persistent_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, int i);

    public static final native int vx_req_account_channel_create_t_set_protected_get(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar);

    public static final native void vx_req_account_channel_create_t_set_protected_set(long j, vx_req_account_channel_create_t vx_req_account_channel_create_tVar, int i);

    public static final native void vx_req_account_channel_delete_create(long j);

    public static final native String vx_req_account_channel_delete_t_account_handle_get(long j, vx_req_account_channel_delete_t vx_req_account_channel_delete_tVar);

    public static final native void vx_req_account_channel_delete_t_account_handle_set(long j, vx_req_account_channel_delete_t vx_req_account_channel_delete_tVar, String str);

    public static final native long vx_req_account_channel_delete_t_base_get(long j, vx_req_account_channel_delete_t vx_req_account_channel_delete_tVar);

    public static final native void vx_req_account_channel_delete_t_base_set(long j, vx_req_account_channel_delete_t vx_req_account_channel_delete_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_channel_delete_t_channel_uri_get(long j, vx_req_account_channel_delete_t vx_req_account_channel_delete_tVar);

    public static final native void vx_req_account_channel_delete_t_channel_uri_set(long j, vx_req_account_channel_delete_t vx_req_account_channel_delete_tVar, String str);

    public static final native void vx_req_account_channel_favorite_delete_create(long j);

    public static final native String vx_req_account_channel_favorite_delete_t_account_handle_get(long j, vx_req_account_channel_favorite_delete_t vx_req_account_channel_favorite_delete_tVar);

    public static final native void vx_req_account_channel_favorite_delete_t_account_handle_set(long j, vx_req_account_channel_favorite_delete_t vx_req_account_channel_favorite_delete_tVar, String str);

    public static final native long vx_req_account_channel_favorite_delete_t_base_get(long j, vx_req_account_channel_favorite_delete_t vx_req_account_channel_favorite_delete_tVar);

    public static final native void vx_req_account_channel_favorite_delete_t_base_set(long j, vx_req_account_channel_favorite_delete_t vx_req_account_channel_favorite_delete_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_account_channel_favorite_delete_t_channel_favorite_id_get(long j, vx_req_account_channel_favorite_delete_t vx_req_account_channel_favorite_delete_tVar);

    public static final native void vx_req_account_channel_favorite_delete_t_channel_favorite_id_set(long j, vx_req_account_channel_favorite_delete_t vx_req_account_channel_favorite_delete_tVar, int i);

    public static final native void vx_req_account_channel_favorite_group_delete_create(long j);

    public static final native String vx_req_account_channel_favorite_group_delete_t_account_handle_get(long j, vx_req_account_channel_favorite_group_delete_t vx_req_account_channel_favorite_group_delete_tVar);

    public static final native void vx_req_account_channel_favorite_group_delete_t_account_handle_set(long j, vx_req_account_channel_favorite_group_delete_t vx_req_account_channel_favorite_group_delete_tVar, String str);

    public static final native long vx_req_account_channel_favorite_group_delete_t_base_get(long j, vx_req_account_channel_favorite_group_delete_t vx_req_account_channel_favorite_group_delete_tVar);

    public static final native void vx_req_account_channel_favorite_group_delete_t_base_set(long j, vx_req_account_channel_favorite_group_delete_t vx_req_account_channel_favorite_group_delete_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_account_channel_favorite_group_delete_t_channel_favorite_group_id_get(long j, vx_req_account_channel_favorite_group_delete_t vx_req_account_channel_favorite_group_delete_tVar);

    public static final native void vx_req_account_channel_favorite_group_delete_t_channel_favorite_group_id_set(long j, vx_req_account_channel_favorite_group_delete_t vx_req_account_channel_favorite_group_delete_tVar, int i);

    public static final native void vx_req_account_channel_favorite_group_set_create(long j);

    public static final native String vx_req_account_channel_favorite_group_set_t_account_handle_get(long j, vx_req_account_channel_favorite_group_set_t vx_req_account_channel_favorite_group_set_tVar);

    public static final native void vx_req_account_channel_favorite_group_set_t_account_handle_set(long j, vx_req_account_channel_favorite_group_set_t vx_req_account_channel_favorite_group_set_tVar, String str);

    public static final native long vx_req_account_channel_favorite_group_set_t_base_get(long j, vx_req_account_channel_favorite_group_set_t vx_req_account_channel_favorite_group_set_tVar);

    public static final native void vx_req_account_channel_favorite_group_set_t_base_set(long j, vx_req_account_channel_favorite_group_set_t vx_req_account_channel_favorite_group_set_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_channel_favorite_group_set_t_channel_favorite_group_data_get(long j, vx_req_account_channel_favorite_group_set_t vx_req_account_channel_favorite_group_set_tVar);

    public static final native void vx_req_account_channel_favorite_group_set_t_channel_favorite_group_data_set(long j, vx_req_account_channel_favorite_group_set_t vx_req_account_channel_favorite_group_set_tVar, String str);

    public static final native int vx_req_account_channel_favorite_group_set_t_channel_favorite_group_id_get(long j, vx_req_account_channel_favorite_group_set_t vx_req_account_channel_favorite_group_set_tVar);

    public static final native void vx_req_account_channel_favorite_group_set_t_channel_favorite_group_id_set(long j, vx_req_account_channel_favorite_group_set_t vx_req_account_channel_favorite_group_set_tVar, int i);

    public static final native String vx_req_account_channel_favorite_group_set_t_channel_favorite_group_name_get(long j, vx_req_account_channel_favorite_group_set_t vx_req_account_channel_favorite_group_set_tVar);

    public static final native void vx_req_account_channel_favorite_group_set_t_channel_favorite_group_name_set(long j, vx_req_account_channel_favorite_group_set_t vx_req_account_channel_favorite_group_set_tVar, String str);

    public static final native void vx_req_account_channel_favorite_set_create(long j);

    public static final native String vx_req_account_channel_favorite_set_t_account_handle_get(long j, vx_req_account_channel_favorite_set_t vx_req_account_channel_favorite_set_tVar);

    public static final native void vx_req_account_channel_favorite_set_t_account_handle_set(long j, vx_req_account_channel_favorite_set_t vx_req_account_channel_favorite_set_tVar, String str);

    public static final native long vx_req_account_channel_favorite_set_t_base_get(long j, vx_req_account_channel_favorite_set_t vx_req_account_channel_favorite_set_tVar);

    public static final native void vx_req_account_channel_favorite_set_t_base_set(long j, vx_req_account_channel_favorite_set_t vx_req_account_channel_favorite_set_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_channel_favorite_set_t_channel_favorite_data_get(long j, vx_req_account_channel_favorite_set_t vx_req_account_channel_favorite_set_tVar);

    public static final native void vx_req_account_channel_favorite_set_t_channel_favorite_data_set(long j, vx_req_account_channel_favorite_set_t vx_req_account_channel_favorite_set_tVar, String str);

    public static final native int vx_req_account_channel_favorite_set_t_channel_favorite_group_id_get(long j, vx_req_account_channel_favorite_set_t vx_req_account_channel_favorite_set_tVar);

    public static final native void vx_req_account_channel_favorite_set_t_channel_favorite_group_id_set(long j, vx_req_account_channel_favorite_set_t vx_req_account_channel_favorite_set_tVar, int i);

    public static final native int vx_req_account_channel_favorite_set_t_channel_favorite_id_get(long j, vx_req_account_channel_favorite_set_t vx_req_account_channel_favorite_set_tVar);

    public static final native void vx_req_account_channel_favorite_set_t_channel_favorite_id_set(long j, vx_req_account_channel_favorite_set_t vx_req_account_channel_favorite_set_tVar, int i);

    public static final native String vx_req_account_channel_favorite_set_t_channel_favorite_label_get(long j, vx_req_account_channel_favorite_set_t vx_req_account_channel_favorite_set_tVar);

    public static final native void vx_req_account_channel_favorite_set_t_channel_favorite_label_set(long j, vx_req_account_channel_favorite_set_t vx_req_account_channel_favorite_set_tVar, String str);

    public static final native String vx_req_account_channel_favorite_set_t_channel_favorite_uri_get(long j, vx_req_account_channel_favorite_set_t vx_req_account_channel_favorite_set_tVar);

    public static final native void vx_req_account_channel_favorite_set_t_channel_favorite_uri_set(long j, vx_req_account_channel_favorite_set_t vx_req_account_channel_favorite_set_tVar, String str);

    public static final native void vx_req_account_channel_favorites_get_list_create(long j);

    public static final native String vx_req_account_channel_favorites_get_list_t_account_handle_get(long j, vx_req_account_channel_favorites_get_list_t vx_req_account_channel_favorites_get_list_tVar);

    public static final native void vx_req_account_channel_favorites_get_list_t_account_handle_set(long j, vx_req_account_channel_favorites_get_list_t vx_req_account_channel_favorites_get_list_tVar, String str);

    public static final native long vx_req_account_channel_favorites_get_list_t_base_get(long j, vx_req_account_channel_favorites_get_list_t vx_req_account_channel_favorites_get_list_tVar);

    public static final native void vx_req_account_channel_favorites_get_list_t_base_set(long j, vx_req_account_channel_favorites_get_list_t vx_req_account_channel_favorites_get_list_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_account_channel_get_acl_create(long j);

    public static final native String vx_req_account_channel_get_acl_t_account_handle_get(long j, vx_req_account_channel_get_acl_t vx_req_account_channel_get_acl_tVar);

    public static final native void vx_req_account_channel_get_acl_t_account_handle_set(long j, vx_req_account_channel_get_acl_t vx_req_account_channel_get_acl_tVar, String str);

    public static final native long vx_req_account_channel_get_acl_t_base_get(long j, vx_req_account_channel_get_acl_t vx_req_account_channel_get_acl_tVar);

    public static final native void vx_req_account_channel_get_acl_t_base_set(long j, vx_req_account_channel_get_acl_t vx_req_account_channel_get_acl_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_channel_get_acl_t_channel_uri_get(long j, vx_req_account_channel_get_acl_t vx_req_account_channel_get_acl_tVar);

    public static final native void vx_req_account_channel_get_acl_t_channel_uri_set(long j, vx_req_account_channel_get_acl_t vx_req_account_channel_get_acl_tVar, String str);

    public static final native void vx_req_account_channel_get_info_create(long j);

    public static final native String vx_req_account_channel_get_info_t_account_handle_get(long j, vx_req_account_channel_get_info_t vx_req_account_channel_get_info_tVar);

    public static final native void vx_req_account_channel_get_info_t_account_handle_set(long j, vx_req_account_channel_get_info_t vx_req_account_channel_get_info_tVar, String str);

    public static final native long vx_req_account_channel_get_info_t_base_get(long j, vx_req_account_channel_get_info_t vx_req_account_channel_get_info_tVar);

    public static final native void vx_req_account_channel_get_info_t_base_set(long j, vx_req_account_channel_get_info_t vx_req_account_channel_get_info_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_channel_get_info_t_channel_uri_get(long j, vx_req_account_channel_get_info_t vx_req_account_channel_get_info_tVar);

    public static final native void vx_req_account_channel_get_info_t_channel_uri_set(long j, vx_req_account_channel_get_info_t vx_req_account_channel_get_info_tVar, String str);

    public static final native void vx_req_account_channel_get_moderators_create(long j);

    public static final native String vx_req_account_channel_get_moderators_t_account_handle_get(long j, vx_req_account_channel_get_moderators_t vx_req_account_channel_get_moderators_tVar);

    public static final native void vx_req_account_channel_get_moderators_t_account_handle_set(long j, vx_req_account_channel_get_moderators_t vx_req_account_channel_get_moderators_tVar, String str);

    public static final native long vx_req_account_channel_get_moderators_t_base_get(long j, vx_req_account_channel_get_moderators_t vx_req_account_channel_get_moderators_tVar);

    public static final native void vx_req_account_channel_get_moderators_t_base_set(long j, vx_req_account_channel_get_moderators_t vx_req_account_channel_get_moderators_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_channel_get_moderators_t_channel_uri_get(long j, vx_req_account_channel_get_moderators_t vx_req_account_channel_get_moderators_tVar);

    public static final native void vx_req_account_channel_get_moderators_t_channel_uri_set(long j, vx_req_account_channel_get_moderators_t vx_req_account_channel_get_moderators_tVar, String str);

    public static final native void vx_req_account_channel_get_participants_create(long j);

    public static final native String vx_req_account_channel_get_participants_t_account_handle_get(long j, vx_req_account_channel_get_participants_t vx_req_account_channel_get_participants_tVar);

    public static final native void vx_req_account_channel_get_participants_t_account_handle_set(long j, vx_req_account_channel_get_participants_t vx_req_account_channel_get_participants_tVar, String str);

    public static final native long vx_req_account_channel_get_participants_t_base_get(long j, vx_req_account_channel_get_participants_t vx_req_account_channel_get_participants_tVar);

    public static final native void vx_req_account_channel_get_participants_t_base_set(long j, vx_req_account_channel_get_participants_t vx_req_account_channel_get_participants_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_channel_get_participants_t_channel_uri_get(long j, vx_req_account_channel_get_participants_t vx_req_account_channel_get_participants_tVar);

    public static final native void vx_req_account_channel_get_participants_t_channel_uri_set(long j, vx_req_account_channel_get_participants_t vx_req_account_channel_get_participants_tVar, String str);

    public static final native int vx_req_account_channel_get_participants_t_page_number_get(long j, vx_req_account_channel_get_participants_t vx_req_account_channel_get_participants_tVar);

    public static final native void vx_req_account_channel_get_participants_t_page_number_set(long j, vx_req_account_channel_get_participants_t vx_req_account_channel_get_participants_tVar, int i);

    public static final native int vx_req_account_channel_get_participants_t_page_size_get(long j, vx_req_account_channel_get_participants_t vx_req_account_channel_get_participants_tVar);

    public static final native void vx_req_account_channel_get_participants_t_page_size_set(long j, vx_req_account_channel_get_participants_t vx_req_account_channel_get_participants_tVar, int i);

    public static final native void vx_req_account_channel_remove_acl_create(long j);

    public static final native String vx_req_account_channel_remove_acl_t_account_handle_get(long j, vx_req_account_channel_remove_acl_t vx_req_account_channel_remove_acl_tVar);

    public static final native void vx_req_account_channel_remove_acl_t_account_handle_set(long j, vx_req_account_channel_remove_acl_t vx_req_account_channel_remove_acl_tVar, String str);

    public static final native String vx_req_account_channel_remove_acl_t_acl_uri_get(long j, vx_req_account_channel_remove_acl_t vx_req_account_channel_remove_acl_tVar);

    public static final native void vx_req_account_channel_remove_acl_t_acl_uri_set(long j, vx_req_account_channel_remove_acl_t vx_req_account_channel_remove_acl_tVar, String str);

    public static final native long vx_req_account_channel_remove_acl_t_base_get(long j, vx_req_account_channel_remove_acl_t vx_req_account_channel_remove_acl_tVar);

    public static final native void vx_req_account_channel_remove_acl_t_base_set(long j, vx_req_account_channel_remove_acl_t vx_req_account_channel_remove_acl_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_channel_remove_acl_t_channel_uri_get(long j, vx_req_account_channel_remove_acl_t vx_req_account_channel_remove_acl_tVar);

    public static final native void vx_req_account_channel_remove_acl_t_channel_uri_set(long j, vx_req_account_channel_remove_acl_t vx_req_account_channel_remove_acl_tVar, String str);

    public static final native void vx_req_account_channel_remove_moderator_create(long j);

    public static final native String vx_req_account_channel_remove_moderator_t_account_handle_get(long j, vx_req_account_channel_remove_moderator_t vx_req_account_channel_remove_moderator_tVar);

    public static final native void vx_req_account_channel_remove_moderator_t_account_handle_set(long j, vx_req_account_channel_remove_moderator_t vx_req_account_channel_remove_moderator_tVar, String str);

    public static final native long vx_req_account_channel_remove_moderator_t_base_get(long j, vx_req_account_channel_remove_moderator_t vx_req_account_channel_remove_moderator_tVar);

    public static final native void vx_req_account_channel_remove_moderator_t_base_set(long j, vx_req_account_channel_remove_moderator_t vx_req_account_channel_remove_moderator_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_channel_remove_moderator_t_channel_name_get(long j, vx_req_account_channel_remove_moderator_t vx_req_account_channel_remove_moderator_tVar);

    public static final native void vx_req_account_channel_remove_moderator_t_channel_name_set(long j, vx_req_account_channel_remove_moderator_t vx_req_account_channel_remove_moderator_tVar, String str);

    public static final native String vx_req_account_channel_remove_moderator_t_channel_uri_get(long j, vx_req_account_channel_remove_moderator_t vx_req_account_channel_remove_moderator_tVar);

    public static final native void vx_req_account_channel_remove_moderator_t_channel_uri_set(long j, vx_req_account_channel_remove_moderator_t vx_req_account_channel_remove_moderator_tVar, String str);

    public static final native String vx_req_account_channel_remove_moderator_t_moderator_uri_get(long j, vx_req_account_channel_remove_moderator_t vx_req_account_channel_remove_moderator_tVar);

    public static final native void vx_req_account_channel_remove_moderator_t_moderator_uri_set(long j, vx_req_account_channel_remove_moderator_t vx_req_account_channel_remove_moderator_tVar, String str);

    public static final native void vx_req_account_channel_search_create(long j);

    public static final native String vx_req_account_channel_search_t_account_handle_get(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar);

    public static final native void vx_req_account_channel_search_t_account_handle_set(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar, String str);

    public static final native long vx_req_account_channel_search_t_base_get(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar);

    public static final native void vx_req_account_channel_search_t_base_set(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_account_channel_search_t_begins_with_get(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar);

    public static final native void vx_req_account_channel_search_t_begins_with_set(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar, int i);

    public static final native int vx_req_account_channel_search_t_channel_active_get(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar);

    public static final native void vx_req_account_channel_search_t_channel_active_set(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar, int i);

    public static final native String vx_req_account_channel_search_t_channel_description_get(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar);

    public static final native void vx_req_account_channel_search_t_channel_description_set(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar, String str);

    public static final native String vx_req_account_channel_search_t_channel_name_get(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar);

    public static final native void vx_req_account_channel_search_t_channel_name_set(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar, String str);

    public static final native int vx_req_account_channel_search_t_channel_type_get(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar);

    public static final native void vx_req_account_channel_search_t_channel_type_set(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar, int i);

    public static final native int vx_req_account_channel_search_t_moderation_type_get(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar);

    public static final native void vx_req_account_channel_search_t_moderation_type_set(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar, int i);

    public static final native int vx_req_account_channel_search_t_page_number_get(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar);

    public static final native void vx_req_account_channel_search_t_page_number_set(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar, int i);

    public static final native int vx_req_account_channel_search_t_page_size_get(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar);

    public static final native void vx_req_account_channel_search_t_page_size_set(long j, vx_req_account_channel_search_t vx_req_account_channel_search_tVar, int i);

    public static final native void vx_req_account_channel_update_create(long j);

    public static final native String vx_req_account_channel_update_t_account_handle_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_account_handle_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, String str);

    public static final native long vx_req_account_channel_update_t_base_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_base_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_account_channel_update_t_capacity_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_capacity_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, int i);

    public static final native String vx_req_account_channel_update_t_channel_desc_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_channel_desc_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, String str);

    public static final native int vx_req_account_channel_update_t_channel_mode_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_channel_mode_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, int i);

    public static final native String vx_req_account_channel_update_t_channel_name_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_channel_name_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, String str);

    public static final native String vx_req_account_channel_update_t_channel_uri_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_channel_uri_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, String str);

    public static final native int vx_req_account_channel_update_t_clamping_dist_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_clamping_dist_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, int i);

    public static final native int vx_req_account_channel_update_t_dist_model_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_dist_model_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, int i);

    public static final native int vx_req_account_channel_update_t_encrypt_audio_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_encrypt_audio_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, int i);

    public static final native double vx_req_account_channel_update_t_max_gain_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_max_gain_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, double d);

    public static final native int vx_req_account_channel_update_t_max_participants_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_max_participants_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, int i);

    public static final native int vx_req_account_channel_update_t_max_range_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_max_range_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, int i);

    public static final native String vx_req_account_channel_update_t_protected_password_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_protected_password_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, String str);

    public static final native double vx_req_account_channel_update_t_roll_off_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_roll_off_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, double d);

    public static final native int vx_req_account_channel_update_t_set_persistent_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_set_persistent_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, int i);

    public static final native int vx_req_account_channel_update_t_set_protected_get(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar);

    public static final native void vx_req_account_channel_update_t_set_protected_set(long j, vx_req_account_channel_update_t vx_req_account_channel_update_tVar, int i);

    public static final native void vx_req_account_create_auto_accept_rule_create(long j);

    public static final native String vx_req_account_create_auto_accept_rule_t_account_handle_get(long j, vx_req_account_create_auto_accept_rule_t vx_req_account_create_auto_accept_rule_tVar);

    public static final native void vx_req_account_create_auto_accept_rule_t_account_handle_set(long j, vx_req_account_create_auto_accept_rule_t vx_req_account_create_auto_accept_rule_tVar, String str);

    public static final native String vx_req_account_create_auto_accept_rule_t_auto_accept_mask_get(long j, vx_req_account_create_auto_accept_rule_t vx_req_account_create_auto_accept_rule_tVar);

    public static final native void vx_req_account_create_auto_accept_rule_t_auto_accept_mask_set(long j, vx_req_account_create_auto_accept_rule_t vx_req_account_create_auto_accept_rule_tVar, String str);

    public static final native String vx_req_account_create_auto_accept_rule_t_auto_accept_nickname_get(long j, vx_req_account_create_auto_accept_rule_t vx_req_account_create_auto_accept_rule_tVar);

    public static final native void vx_req_account_create_auto_accept_rule_t_auto_accept_nickname_set(long j, vx_req_account_create_auto_accept_rule_t vx_req_account_create_auto_accept_rule_tVar, String str);

    public static final native int vx_req_account_create_auto_accept_rule_t_auto_add_as_buddy_get(long j, vx_req_account_create_auto_accept_rule_t vx_req_account_create_auto_accept_rule_tVar);

    public static final native void vx_req_account_create_auto_accept_rule_t_auto_add_as_buddy_set(long j, vx_req_account_create_auto_accept_rule_t vx_req_account_create_auto_accept_rule_tVar, int i);

    public static final native long vx_req_account_create_auto_accept_rule_t_base_get(long j, vx_req_account_create_auto_accept_rule_t vx_req_account_create_auto_accept_rule_tVar);

    public static final native void vx_req_account_create_auto_accept_rule_t_base_set(long j, vx_req_account_create_auto_accept_rule_t vx_req_account_create_auto_accept_rule_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_account_create_block_rule_create(long j);

    public static final native String vx_req_account_create_block_rule_t_account_handle_get(long j, vx_req_account_create_block_rule_t vx_req_account_create_block_rule_tVar);

    public static final native void vx_req_account_create_block_rule_t_account_handle_set(long j, vx_req_account_create_block_rule_t vx_req_account_create_block_rule_tVar, String str);

    public static final native long vx_req_account_create_block_rule_t_base_get(long j, vx_req_account_create_block_rule_t vx_req_account_create_block_rule_tVar);

    public static final native void vx_req_account_create_block_rule_t_base_set(long j, vx_req_account_create_block_rule_t vx_req_account_create_block_rule_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_create_block_rule_t_block_mask_get(long j, vx_req_account_create_block_rule_t vx_req_account_create_block_rule_tVar);

    public static final native void vx_req_account_create_block_rule_t_block_mask_set(long j, vx_req_account_create_block_rule_t vx_req_account_create_block_rule_tVar, String str);

    public static final native int vx_req_account_create_block_rule_t_presence_only_get(long j, vx_req_account_create_block_rule_t vx_req_account_create_block_rule_tVar);

    public static final native void vx_req_account_create_block_rule_t_presence_only_set(long j, vx_req_account_create_block_rule_t vx_req_account_create_block_rule_tVar, int i);

    public static final native void vx_req_account_delete_auto_accept_rule_create(long j);

    public static final native String vx_req_account_delete_auto_accept_rule_t_account_handle_get(long j, vx_req_account_delete_auto_accept_rule_t vx_req_account_delete_auto_accept_rule_tVar);

    public static final native void vx_req_account_delete_auto_accept_rule_t_account_handle_set(long j, vx_req_account_delete_auto_accept_rule_t vx_req_account_delete_auto_accept_rule_tVar, String str);

    public static final native String vx_req_account_delete_auto_accept_rule_t_auto_accept_mask_get(long j, vx_req_account_delete_auto_accept_rule_t vx_req_account_delete_auto_accept_rule_tVar);

    public static final native void vx_req_account_delete_auto_accept_rule_t_auto_accept_mask_set(long j, vx_req_account_delete_auto_accept_rule_t vx_req_account_delete_auto_accept_rule_tVar, String str);

    public static final native long vx_req_account_delete_auto_accept_rule_t_base_get(long j, vx_req_account_delete_auto_accept_rule_t vx_req_account_delete_auto_accept_rule_tVar);

    public static final native void vx_req_account_delete_auto_accept_rule_t_base_set(long j, vx_req_account_delete_auto_accept_rule_t vx_req_account_delete_auto_accept_rule_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_account_delete_block_rule_create(long j);

    public static final native String vx_req_account_delete_block_rule_t_account_handle_get(long j, vx_req_account_delete_block_rule_t vx_req_account_delete_block_rule_tVar);

    public static final native void vx_req_account_delete_block_rule_t_account_handle_set(long j, vx_req_account_delete_block_rule_t vx_req_account_delete_block_rule_tVar, String str);

    public static final native long vx_req_account_delete_block_rule_t_base_get(long j, vx_req_account_delete_block_rule_t vx_req_account_delete_block_rule_tVar);

    public static final native void vx_req_account_delete_block_rule_t_base_set(long j, vx_req_account_delete_block_rule_t vx_req_account_delete_block_rule_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_delete_block_rule_t_block_mask_get(long j, vx_req_account_delete_block_rule_t vx_req_account_delete_block_rule_tVar);

    public static final native void vx_req_account_delete_block_rule_t_block_mask_set(long j, vx_req_account_delete_block_rule_t vx_req_account_delete_block_rule_tVar, String str);

    public static final native void vx_req_account_get_account_create(long j);

    public static final native String vx_req_account_get_account_t_account_handle_get(long j, vx_req_account_get_account_t vx_req_account_get_account_tVar);

    public static final native void vx_req_account_get_account_t_account_handle_set(long j, vx_req_account_get_account_t vx_req_account_get_account_tVar, String str);

    public static final native long vx_req_account_get_account_t_base_get(long j, vx_req_account_get_account_t vx_req_account_get_account_tVar);

    public static final native void vx_req_account_get_account_t_base_set(long j, vx_req_account_get_account_t vx_req_account_get_account_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_get_account_t_uri_get(long j, vx_req_account_get_account_t vx_req_account_get_account_tVar);

    public static final native void vx_req_account_get_account_t_uri_set(long j, vx_req_account_get_account_t vx_req_account_get_account_tVar, String str);

    public static final native void vx_req_account_get_session_fonts_create(long j);

    public static final native String vx_req_account_get_session_fonts_t_account_handle_get(long j, vx_req_account_get_session_fonts_t vx_req_account_get_session_fonts_tVar);

    public static final native void vx_req_account_get_session_fonts_t_account_handle_set(long j, vx_req_account_get_session_fonts_t vx_req_account_get_session_fonts_tVar, String str);

    public static final native long vx_req_account_get_session_fonts_t_base_get(long j, vx_req_account_get_session_fonts_t vx_req_account_get_session_fonts_tVar);

    public static final native void vx_req_account_get_session_fonts_t_base_set(long j, vx_req_account_get_session_fonts_t vx_req_account_get_session_fonts_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_account_get_template_fonts_create(long j);

    public static final native String vx_req_account_get_template_fonts_t_account_handle_get(long j, vx_req_account_get_template_fonts_t vx_req_account_get_template_fonts_tVar);

    public static final native void vx_req_account_get_template_fonts_t_account_handle_set(long j, vx_req_account_get_template_fonts_t vx_req_account_get_template_fonts_tVar, String str);

    public static final native long vx_req_account_get_template_fonts_t_base_get(long j, vx_req_account_get_template_fonts_t vx_req_account_get_template_fonts_tVar);

    public static final native void vx_req_account_get_template_fonts_t_base_set(long j, vx_req_account_get_template_fonts_t vx_req_account_get_template_fonts_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_account_list_auto_accept_rules_create(long j);

    public static final native String vx_req_account_list_auto_accept_rules_t_account_handle_get(long j, vx_req_account_list_auto_accept_rules_t vx_req_account_list_auto_accept_rules_tVar);

    public static final native void vx_req_account_list_auto_accept_rules_t_account_handle_set(long j, vx_req_account_list_auto_accept_rules_t vx_req_account_list_auto_accept_rules_tVar, String str);

    public static final native long vx_req_account_list_auto_accept_rules_t_base_get(long j, vx_req_account_list_auto_accept_rules_t vx_req_account_list_auto_accept_rules_tVar);

    public static final native void vx_req_account_list_auto_accept_rules_t_base_set(long j, vx_req_account_list_auto_accept_rules_t vx_req_account_list_auto_accept_rules_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_account_list_block_rules_create(long j);

    public static final native String vx_req_account_list_block_rules_t_account_handle_get(long j, vx_req_account_list_block_rules_t vx_req_account_list_block_rules_tVar);

    public static final native void vx_req_account_list_block_rules_t_account_handle_set(long j, vx_req_account_list_block_rules_t vx_req_account_list_block_rules_tVar, String str);

    public static final native long vx_req_account_list_block_rules_t_base_get(long j, vx_req_account_list_block_rules_t vx_req_account_list_block_rules_tVar);

    public static final native void vx_req_account_list_block_rules_t_base_set(long j, vx_req_account_list_block_rules_t vx_req_account_list_block_rules_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_account_list_buddies_and_groups_create(long j);

    public static final native String vx_req_account_list_buddies_and_groups_t_account_handle_get(long j, vx_req_account_list_buddies_and_groups_t vx_req_account_list_buddies_and_groups_tVar);

    public static final native void vx_req_account_list_buddies_and_groups_t_account_handle_set(long j, vx_req_account_list_buddies_and_groups_t vx_req_account_list_buddies_and_groups_tVar, String str);

    public static final native long vx_req_account_list_buddies_and_groups_t_base_get(long j, vx_req_account_list_buddies_and_groups_t vx_req_account_list_buddies_and_groups_tVar);

    public static final native void vx_req_account_list_buddies_and_groups_t_base_set(long j, vx_req_account_list_buddies_and_groups_t vx_req_account_list_buddies_and_groups_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_account_login_create(long j);

    public static final native String vx_req_account_login_t_acct_mgmt_server_get(long j, vx_req_account_login_t vx_req_account_login_tVar);

    public static final native void vx_req_account_login_t_acct_mgmt_server_set(long j, vx_req_account_login_t vx_req_account_login_tVar, String str);

    public static final native String vx_req_account_login_t_acct_name_get(long j, vx_req_account_login_t vx_req_account_login_tVar);

    public static final native void vx_req_account_login_t_acct_name_set(long j, vx_req_account_login_t vx_req_account_login_tVar, String str);

    public static final native String vx_req_account_login_t_acct_password_get(long j, vx_req_account_login_t vx_req_account_login_tVar);

    public static final native void vx_req_account_login_t_acct_password_set(long j, vx_req_account_login_t vx_req_account_login_tVar, String str);

    public static final native int vx_req_account_login_t_answer_mode_get(long j, vx_req_account_login_t vx_req_account_login_tVar);

    public static final native void vx_req_account_login_t_answer_mode_set(long j, vx_req_account_login_t vx_req_account_login_tVar, int i);

    public static final native String vx_req_account_login_t_application_override_get(long j, vx_req_account_login_t vx_req_account_login_tVar);

    public static final native void vx_req_account_login_t_application_override_set(long j, vx_req_account_login_t vx_req_account_login_tVar, String str);

    public static final native String vx_req_account_login_t_application_token_get(long j, vx_req_account_login_t vx_req_account_login_tVar);

    public static final native void vx_req_account_login_t_application_token_set(long j, vx_req_account_login_t vx_req_account_login_tVar, String str);

    public static final native int vx_req_account_login_t_autopost_crash_dumps_get(long j, vx_req_account_login_t vx_req_account_login_tVar);

    public static final native void vx_req_account_login_t_autopost_crash_dumps_set(long j, vx_req_account_login_t vx_req_account_login_tVar, int i);

    public static final native long vx_req_account_login_t_base_get(long j, vx_req_account_login_t vx_req_account_login_tVar);

    public static final native void vx_req_account_login_t_base_set(long j, vx_req_account_login_t vx_req_account_login_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_account_login_t_buddy_management_mode_get(long j, vx_req_account_login_t vx_req_account_login_tVar);

    public static final native void vx_req_account_login_t_buddy_management_mode_set(long j, vx_req_account_login_t vx_req_account_login_tVar, int i);

    public static final native String vx_req_account_login_t_connector_handle_get(long j, vx_req_account_login_t vx_req_account_login_tVar);

    public static final native void vx_req_account_login_t_connector_handle_set(long j, vx_req_account_login_t vx_req_account_login_tVar, String str);

    public static final native int vx_req_account_login_t_enable_buddies_and_presence_get(long j, vx_req_account_login_t vx_req_account_login_tVar);

    public static final native void vx_req_account_login_t_enable_buddies_and_presence_set(long j, vx_req_account_login_t vx_req_account_login_tVar, int i);

    public static final native int vx_req_account_login_t_enable_client_ringback_get(long j, vx_req_account_login_t vx_req_account_login_tVar);

    public static final native void vx_req_account_login_t_enable_client_ringback_set(long j, vx_req_account_login_t vx_req_account_login_tVar, int i);

    public static final native int vx_req_account_login_t_enable_text_get(long j, vx_req_account_login_t vx_req_account_login_tVar);

    public static final native void vx_req_account_login_t_enable_text_set(long j, vx_req_account_login_t vx_req_account_login_tVar, int i);

    public static final native int vx_req_account_login_t_participant_property_frequency_get(long j, vx_req_account_login_t vx_req_account_login_tVar);

    public static final native void vx_req_account_login_t_participant_property_frequency_set(long j, vx_req_account_login_t vx_req_account_login_tVar, int i);

    public static final native void vx_req_account_logout_create(long j);

    public static final native String vx_req_account_logout_t_account_handle_get(long j, vx_req_account_logout_t vx_req_account_logout_tVar);

    public static final native void vx_req_account_logout_t_account_handle_set(long j, vx_req_account_logout_t vx_req_account_logout_tVar, String str);

    public static final native long vx_req_account_logout_t_base_get(long j, vx_req_account_logout_t vx_req_account_logout_tVar);

    public static final native void vx_req_account_logout_t_base_set(long j, vx_req_account_logout_t vx_req_account_logout_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_logout_t_logout_reason_get(long j, vx_req_account_logout_t vx_req_account_logout_tVar);

    public static final native void vx_req_account_logout_t_logout_reason_set(long j, vx_req_account_logout_t vx_req_account_logout_tVar, String str);

    public static final native void vx_req_account_post_crash_dump_create(long j);

    public static final native String vx_req_account_post_crash_dump_t_account_handle_get(long j, vx_req_account_post_crash_dump_t vx_req_account_post_crash_dump_tVar);

    public static final native void vx_req_account_post_crash_dump_t_account_handle_set(long j, vx_req_account_post_crash_dump_t vx_req_account_post_crash_dump_tVar, String str);

    public static final native long vx_req_account_post_crash_dump_t_base_get(long j, vx_req_account_post_crash_dump_t vx_req_account_post_crash_dump_tVar);

    public static final native void vx_req_account_post_crash_dump_t_base_set(long j, vx_req_account_post_crash_dump_t vx_req_account_post_crash_dump_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_post_crash_dump_t_crash_dump_get(long j, vx_req_account_post_crash_dump_t vx_req_account_post_crash_dump_tVar);

    public static final native void vx_req_account_post_crash_dump_t_crash_dump_set(long j, vx_req_account_post_crash_dump_t vx_req_account_post_crash_dump_tVar, String str);

    public static final native void vx_req_account_send_message_create(long j);

    public static final native String vx_req_account_send_message_t_account_handle_get(long j, vx_req_account_send_message_t vx_req_account_send_message_tVar);

    public static final native void vx_req_account_send_message_t_account_handle_set(long j, vx_req_account_send_message_t vx_req_account_send_message_tVar, String str);

    public static final native String vx_req_account_send_message_t_alias_username_get(long j, vx_req_account_send_message_t vx_req_account_send_message_tVar);

    public static final native void vx_req_account_send_message_t_alias_username_set(long j, vx_req_account_send_message_t vx_req_account_send_message_tVar, String str);

    public static final native long vx_req_account_send_message_t_base_get(long j, vx_req_account_send_message_t vx_req_account_send_message_tVar);

    public static final native void vx_req_account_send_message_t_base_set(long j, vx_req_account_send_message_t vx_req_account_send_message_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_send_message_t_message_body_get(long j, vx_req_account_send_message_t vx_req_account_send_message_tVar);

    public static final native void vx_req_account_send_message_t_message_body_set(long j, vx_req_account_send_message_t vx_req_account_send_message_tVar, String str);

    public static final native String vx_req_account_send_message_t_message_header_get(long j, vx_req_account_send_message_t vx_req_account_send_message_tVar);

    public static final native void vx_req_account_send_message_t_message_header_set(long j, vx_req_account_send_message_t vx_req_account_send_message_tVar, String str);

    public static final native String vx_req_account_send_message_t_user_uri_get(long j, vx_req_account_send_message_t vx_req_account_send_message_tVar);

    public static final native void vx_req_account_send_message_t_user_uri_set(long j, vx_req_account_send_message_t vx_req_account_send_message_tVar, String str);

    public static final native void vx_req_account_send_sms_create(long j);

    public static final native String vx_req_account_send_sms_t_account_handle_get(long j, vx_req_account_send_sms_t vx_req_account_send_sms_tVar);

    public static final native void vx_req_account_send_sms_t_account_handle_set(long j, vx_req_account_send_sms_t vx_req_account_send_sms_tVar, String str);

    public static final native long vx_req_account_send_sms_t_base_get(long j, vx_req_account_send_sms_t vx_req_account_send_sms_tVar);

    public static final native void vx_req_account_send_sms_t_base_set(long j, vx_req_account_send_sms_t vx_req_account_send_sms_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_send_sms_t_content_get(long j, vx_req_account_send_sms_t vx_req_account_send_sms_tVar);

    public static final native void vx_req_account_send_sms_t_content_set(long j, vx_req_account_send_sms_t vx_req_account_send_sms_tVar, String str);

    public static final native String vx_req_account_send_sms_t_recipient_uri_get(long j, vx_req_account_send_sms_t vx_req_account_send_sms_tVar);

    public static final native void vx_req_account_send_sms_t_recipient_uri_set(long j, vx_req_account_send_sms_t vx_req_account_send_sms_tVar, String str);

    public static final native void vx_req_account_send_subscription_reply_create(long j);

    public static final native String vx_req_account_send_subscription_reply_t_account_handle_get(long j, vx_req_account_send_subscription_reply_t vx_req_account_send_subscription_reply_tVar);

    public static final native void vx_req_account_send_subscription_reply_t_account_handle_set(long j, vx_req_account_send_subscription_reply_t vx_req_account_send_subscription_reply_tVar, String str);

    public static final native int vx_req_account_send_subscription_reply_t_auto_accept_get(long j, vx_req_account_send_subscription_reply_t vx_req_account_send_subscription_reply_tVar);

    public static final native void vx_req_account_send_subscription_reply_t_auto_accept_set(long j, vx_req_account_send_subscription_reply_t vx_req_account_send_subscription_reply_tVar, int i);

    public static final native long vx_req_account_send_subscription_reply_t_base_get(long j, vx_req_account_send_subscription_reply_t vx_req_account_send_subscription_reply_tVar);

    public static final native void vx_req_account_send_subscription_reply_t_base_set(long j, vx_req_account_send_subscription_reply_t vx_req_account_send_subscription_reply_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_send_subscription_reply_t_buddy_uri_get(long j, vx_req_account_send_subscription_reply_t vx_req_account_send_subscription_reply_tVar);

    public static final native void vx_req_account_send_subscription_reply_t_buddy_uri_set(long j, vx_req_account_send_subscription_reply_t vx_req_account_send_subscription_reply_tVar, String str);

    public static final native int vx_req_account_send_subscription_reply_t_rule_type_get(long j, vx_req_account_send_subscription_reply_t vx_req_account_send_subscription_reply_tVar);

    public static final native void vx_req_account_send_subscription_reply_t_rule_type_set(long j, vx_req_account_send_subscription_reply_t vx_req_account_send_subscription_reply_tVar, int i);

    public static final native String vx_req_account_send_subscription_reply_t_subscription_handle_get(long j, vx_req_account_send_subscription_reply_t vx_req_account_send_subscription_reply_tVar);

    public static final native void vx_req_account_send_subscription_reply_t_subscription_handle_set(long j, vx_req_account_send_subscription_reply_t vx_req_account_send_subscription_reply_tVar, String str);

    public static final native void vx_req_account_send_user_app_data_create(long j);

    public static final native String vx_req_account_send_user_app_data_t_account_handle_get(long j, vx_req_account_send_user_app_data_t vx_req_account_send_user_app_data_tVar);

    public static final native void vx_req_account_send_user_app_data_t_account_handle_set(long j, vx_req_account_send_user_app_data_t vx_req_account_send_user_app_data_tVar, String str);

    public static final native long vx_req_account_send_user_app_data_t_base_get(long j, vx_req_account_send_user_app_data_t vx_req_account_send_user_app_data_tVar);

    public static final native void vx_req_account_send_user_app_data_t_base_set(long j, vx_req_account_send_user_app_data_t vx_req_account_send_user_app_data_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_send_user_app_data_t_content_get(long j, vx_req_account_send_user_app_data_t vx_req_account_send_user_app_data_tVar);

    public static final native void vx_req_account_send_user_app_data_t_content_set(long j, vx_req_account_send_user_app_data_t vx_req_account_send_user_app_data_tVar, String str);

    public static final native String vx_req_account_send_user_app_data_t_content_type_get(long j, vx_req_account_send_user_app_data_t vx_req_account_send_user_app_data_tVar);

    public static final native void vx_req_account_send_user_app_data_t_content_type_set(long j, vx_req_account_send_user_app_data_t vx_req_account_send_user_app_data_tVar, String str);

    public static final native String vx_req_account_send_user_app_data_t_to_uri_get(long j, vx_req_account_send_user_app_data_t vx_req_account_send_user_app_data_tVar);

    public static final native void vx_req_account_send_user_app_data_t_to_uri_set(long j, vx_req_account_send_user_app_data_t vx_req_account_send_user_app_data_tVar, String str);

    public static final native void vx_req_account_set_login_properties_create(long j);

    public static final native String vx_req_account_set_login_properties_t_account_handle_get(long j, vx_req_account_set_login_properties_t vx_req_account_set_login_properties_tVar);

    public static final native void vx_req_account_set_login_properties_t_account_handle_set(long j, vx_req_account_set_login_properties_t vx_req_account_set_login_properties_tVar, String str);

    public static final native int vx_req_account_set_login_properties_t_answer_mode_get(long j, vx_req_account_set_login_properties_t vx_req_account_set_login_properties_tVar);

    public static final native void vx_req_account_set_login_properties_t_answer_mode_set(long j, vx_req_account_set_login_properties_t vx_req_account_set_login_properties_tVar, int i);

    public static final native long vx_req_account_set_login_properties_t_base_get(long j, vx_req_account_set_login_properties_t vx_req_account_set_login_properties_tVar);

    public static final native void vx_req_account_set_login_properties_t_base_set(long j, vx_req_account_set_login_properties_t vx_req_account_set_login_properties_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_account_set_login_properties_t_participant_property_frequency_get(long j, vx_req_account_set_login_properties_t vx_req_account_set_login_properties_tVar);

    public static final native void vx_req_account_set_login_properties_t_participant_property_frequency_set(long j, vx_req_account_set_login_properties_t vx_req_account_set_login_properties_tVar, int i);

    public static final native void vx_req_account_set_presence_create(long j);

    public static final native String vx_req_account_set_presence_t_account_handle_get(long j, vx_req_account_set_presence_t vx_req_account_set_presence_tVar);

    public static final native void vx_req_account_set_presence_t_account_handle_set(long j, vx_req_account_set_presence_t vx_req_account_set_presence_tVar, String str);

    public static final native long vx_req_account_set_presence_t_base_get(long j, vx_req_account_set_presence_t vx_req_account_set_presence_tVar);

    public static final native void vx_req_account_set_presence_t_base_set(long j, vx_req_account_set_presence_t vx_req_account_set_presence_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_set_presence_t_custom_message_get(long j, vx_req_account_set_presence_t vx_req_account_set_presence_tVar);

    public static final native void vx_req_account_set_presence_t_custom_message_set(long j, vx_req_account_set_presence_t vx_req_account_set_presence_tVar, String str);

    public static final native int vx_req_account_set_presence_t_presence_get(long j, vx_req_account_set_presence_t vx_req_account_set_presence_tVar);

    public static final native void vx_req_account_set_presence_t_presence_set(long j, vx_req_account_set_presence_t vx_req_account_set_presence_tVar, int i);

    public static final native void vx_req_account_update_account_create(long j);

    public static final native String vx_req_account_update_account_t_account_handle_get(long j, vx_req_account_update_account_t vx_req_account_update_account_tVar);

    public static final native void vx_req_account_update_account_t_account_handle_set(long j, vx_req_account_update_account_t vx_req_account_update_account_tVar, String str);

    public static final native long vx_req_account_update_account_t_base_get(long j, vx_req_account_update_account_t vx_req_account_update_account_tVar);

    public static final native void vx_req_account_update_account_t_base_set(long j, vx_req_account_update_account_t vx_req_account_update_account_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_account_update_account_t_displayname_get(long j, vx_req_account_update_account_t vx_req_account_update_account_tVar);

    public static final native void vx_req_account_update_account_t_displayname_set(long j, vx_req_account_update_account_t vx_req_account_update_account_tVar, String str);

    public static final native void vx_req_account_web_call_create(long j);

    public static final native String vx_req_account_web_call_t_account_handle_get(long j, vx_req_account_web_call_t vx_req_account_web_call_tVar);

    public static final native void vx_req_account_web_call_t_account_handle_set(long j, vx_req_account_web_call_t vx_req_account_web_call_tVar, String str);

    public static final native long vx_req_account_web_call_t_base_get(long j, vx_req_account_web_call_t vx_req_account_web_call_tVar);

    public static final native void vx_req_account_web_call_t_base_set(long j, vx_req_account_web_call_t vx_req_account_web_call_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_account_web_call_t_parameter_count_get(long j, vx_req_account_web_call_t vx_req_account_web_call_tVar);

    public static final native void vx_req_account_web_call_t_parameter_count_set(long j, vx_req_account_web_call_t vx_req_account_web_call_tVar, int i);

    public static final native long vx_req_account_web_call_t_parameters_get(long j, vx_req_account_web_call_t vx_req_account_web_call_tVar);

    public static final native void vx_req_account_web_call_t_parameters_set(long j, vx_req_account_web_call_t vx_req_account_web_call_tVar, long j2);

    public static final native String vx_req_account_web_call_t_relative_path_get(long j, vx_req_account_web_call_t vx_req_account_web_call_tVar);

    public static final native void vx_req_account_web_call_t_relative_path_set(long j, vx_req_account_web_call_t vx_req_account_web_call_tVar, String str);

    public static final native void vx_req_aux_capture_audio_start_create(long j);

    public static final native long vx_req_aux_capture_audio_start_t_base_get(long j, vx_req_aux_capture_audio_start_t vx_req_aux_capture_audio_start_tVar);

    public static final native void vx_req_aux_capture_audio_start_t_base_set(long j, vx_req_aux_capture_audio_start_t vx_req_aux_capture_audio_start_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_aux_capture_audio_start_t_duration_get(long j, vx_req_aux_capture_audio_start_t vx_req_aux_capture_audio_start_tVar);

    public static final native void vx_req_aux_capture_audio_start_t_duration_set(long j, vx_req_aux_capture_audio_start_t vx_req_aux_capture_audio_start_tVar, int i);

    public static final native void vx_req_aux_capture_audio_stop_create(long j);

    public static final native long vx_req_aux_capture_audio_stop_t_base_get(long j, vx_req_aux_capture_audio_stop_t vx_req_aux_capture_audio_stop_tVar);

    public static final native void vx_req_aux_capture_audio_stop_t_base_set(long j, vx_req_aux_capture_audio_stop_t vx_req_aux_capture_audio_stop_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_aux_connectivity_info_create(long j);

    public static final native String vx_req_aux_connectivity_info_t_acct_mgmt_server_get(long j, vx_req_aux_connectivity_info_t vx_req_aux_connectivity_info_tVar);

    public static final native void vx_req_aux_connectivity_info_t_acct_mgmt_server_set(long j, vx_req_aux_connectivity_info_t vx_req_aux_connectivity_info_tVar, String str);

    public static final native long vx_req_aux_connectivity_info_t_base_get(long j, vx_req_aux_connectivity_info_t vx_req_aux_connectivity_info_tVar);

    public static final native void vx_req_aux_connectivity_info_t_base_set(long j, vx_req_aux_connectivity_info_t vx_req_aux_connectivity_info_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_aux_connectivity_info_t_echo_port_get(long j, vx_req_aux_connectivity_info_t vx_req_aux_connectivity_info_tVar);

    public static final native void vx_req_aux_connectivity_info_t_echo_port_set(long j, vx_req_aux_connectivity_info_t vx_req_aux_connectivity_info_tVar, int i);

    public static final native String vx_req_aux_connectivity_info_t_echo_server_get(long j, vx_req_aux_connectivity_info_t vx_req_aux_connectivity_info_tVar);

    public static final native void vx_req_aux_connectivity_info_t_echo_server_set(long j, vx_req_aux_connectivity_info_t vx_req_aux_connectivity_info_tVar, String str);

    public static final native String vx_req_aux_connectivity_info_t_stun_server_get(long j, vx_req_aux_connectivity_info_t vx_req_aux_connectivity_info_tVar);

    public static final native void vx_req_aux_connectivity_info_t_stun_server_set(long j, vx_req_aux_connectivity_info_t vx_req_aux_connectivity_info_tVar, String str);

    public static final native int vx_req_aux_connectivity_info_t_timeout_get(long j, vx_req_aux_connectivity_info_t vx_req_aux_connectivity_info_tVar);

    public static final native void vx_req_aux_connectivity_info_t_timeout_set(long j, vx_req_aux_connectivity_info_t vx_req_aux_connectivity_info_tVar, int i);

    public static final native String vx_req_aux_connectivity_info_t_well_known_ip_get(long j, vx_req_aux_connectivity_info_t vx_req_aux_connectivity_info_tVar);

    public static final native void vx_req_aux_connectivity_info_t_well_known_ip_set(long j, vx_req_aux_connectivity_info_t vx_req_aux_connectivity_info_tVar, String str);

    public static final native void vx_req_aux_create_account_create(long j);

    public static final native String vx_req_aux_create_account_t_age_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_age_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, String str);

    public static final native long vx_req_aux_create_account_t_base_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_base_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native long vx_req_aux_create_account_t_credentials_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_credentials_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, long j2, vx_generic_credentials vx_generic_credentialsVar);

    public static final native String vx_req_aux_create_account_t_displayname_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_displayname_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, String str);

    public static final native String vx_req_aux_create_account_t_email_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_email_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, String str);

    public static final native String vx_req_aux_create_account_t_ext_id_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_ext_id_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, String str);

    public static final native String vx_req_aux_create_account_t_ext_profile_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_ext_profile_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, String str);

    public static final native String vx_req_aux_create_account_t_firstname_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_firstname_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, String str);

    public static final native String vx_req_aux_create_account_t_gender_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_gender_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, String str);

    public static final native String vx_req_aux_create_account_t_lang_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_lang_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, String str);

    public static final native String vx_req_aux_create_account_t_lastname_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_lastname_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, String str);

    public static final native String vx_req_aux_create_account_t_number_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_number_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, String str);

    public static final native String vx_req_aux_create_account_t_password_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_password_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, String str);

    public static final native String vx_req_aux_create_account_t_phone_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_phone_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, String str);

    public static final native String vx_req_aux_create_account_t_timezone_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_timezone_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, String str);

    public static final native String vx_req_aux_create_account_t_user_name_get(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar);

    public static final native void vx_req_aux_create_account_t_user_name_set(long j, vx_req_aux_create_account_t vx_req_aux_create_account_tVar, String str);

    public static final native void vx_req_aux_deactivate_account_create(long j);

    public static final native long vx_req_aux_deactivate_account_t_base_get(long j, vx_req_aux_deactivate_account_t vx_req_aux_deactivate_account_tVar);

    public static final native void vx_req_aux_deactivate_account_t_base_set(long j, vx_req_aux_deactivate_account_t vx_req_aux_deactivate_account_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native long vx_req_aux_deactivate_account_t_credentials_get(long j, vx_req_aux_deactivate_account_t vx_req_aux_deactivate_account_tVar);

    public static final native void vx_req_aux_deactivate_account_t_credentials_set(long j, vx_req_aux_deactivate_account_t vx_req_aux_deactivate_account_tVar, long j2, vx_generic_credentials vx_generic_credentialsVar);

    public static final native String vx_req_aux_deactivate_account_t_user_name_get(long j, vx_req_aux_deactivate_account_t vx_req_aux_deactivate_account_tVar);

    public static final native void vx_req_aux_deactivate_account_t_user_name_set(long j, vx_req_aux_deactivate_account_t vx_req_aux_deactivate_account_tVar, String str);

    public static final native void vx_req_aux_diagnostic_state_dump_create(long j);

    public static final native long vx_req_aux_diagnostic_state_dump_t_base_get(long j, vx_req_aux_diagnostic_state_dump_t vx_req_aux_diagnostic_state_dump_tVar);

    public static final native void vx_req_aux_diagnostic_state_dump_t_base_set(long j, vx_req_aux_diagnostic_state_dump_t vx_req_aux_diagnostic_state_dump_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_aux_diagnostic_state_dump_t_level_get(long j, vx_req_aux_diagnostic_state_dump_t vx_req_aux_diagnostic_state_dump_tVar);

    public static final native void vx_req_aux_diagnostic_state_dump_t_level_set(long j, vx_req_aux_diagnostic_state_dump_t vx_req_aux_diagnostic_state_dump_tVar, int i);

    public static final native void vx_req_aux_get_capture_devices_create(long j);

    public static final native long vx_req_aux_get_capture_devices_t_base_get(long j, vx_req_aux_get_capture_devices_t vx_req_aux_get_capture_devices_tVar);

    public static final native void vx_req_aux_get_capture_devices_t_base_set(long j, vx_req_aux_get_capture_devices_t vx_req_aux_get_capture_devices_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_aux_get_mic_level_create(long j);

    public static final native long vx_req_aux_get_mic_level_t_base_get(long j, vx_req_aux_get_mic_level_t vx_req_aux_get_mic_level_tVar);

    public static final native void vx_req_aux_get_mic_level_t_base_set(long j, vx_req_aux_get_mic_level_t vx_req_aux_get_mic_level_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_aux_get_render_devices_create(long j);

    public static final native long vx_req_aux_get_render_devices_t_base_get(long j, vx_req_aux_get_render_devices_t vx_req_aux_get_render_devices_tVar);

    public static final native void vx_req_aux_get_render_devices_t_base_set(long j, vx_req_aux_get_render_devices_t vx_req_aux_get_render_devices_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_aux_get_speaker_level_create(long j);

    public static final native long vx_req_aux_get_speaker_level_t_base_get(long j, vx_req_aux_get_speaker_level_t vx_req_aux_get_speaker_level_tVar);

    public static final native void vx_req_aux_get_speaker_level_t_base_set(long j, vx_req_aux_get_speaker_level_t vx_req_aux_get_speaker_level_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_aux_get_vad_properties_create(long j);

    public static final native long vx_req_aux_get_vad_properties_t_base_get(long j, vx_req_aux_get_vad_properties_t vx_req_aux_get_vad_properties_tVar);

    public static final native void vx_req_aux_get_vad_properties_t_base_set(long j, vx_req_aux_get_vad_properties_t vx_req_aux_get_vad_properties_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_aux_global_monitor_keyboard_mouse_create(long j);

    public static final native long vx_req_aux_global_monitor_keyboard_mouse_t_base_get(long j, vx_req_aux_global_monitor_keyboard_mouse_t vx_req_aux_global_monitor_keyboard_mouse_tVar);

    public static final native void vx_req_aux_global_monitor_keyboard_mouse_t_base_set(long j, vx_req_aux_global_monitor_keyboard_mouse_t vx_req_aux_global_monitor_keyboard_mouse_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_aux_global_monitor_keyboard_mouse_t_code_count_get(long j, vx_req_aux_global_monitor_keyboard_mouse_t vx_req_aux_global_monitor_keyboard_mouse_tVar);

    public static final native void vx_req_aux_global_monitor_keyboard_mouse_t_code_count_set(long j, vx_req_aux_global_monitor_keyboard_mouse_t vx_req_aux_global_monitor_keyboard_mouse_tVar, int i);

    public static final native long vx_req_aux_global_monitor_keyboard_mouse_t_codes_get(long j, vx_req_aux_global_monitor_keyboard_mouse_t vx_req_aux_global_monitor_keyboard_mouse_tVar);

    public static final native void vx_req_aux_global_monitor_keyboard_mouse_t_codes_set(long j, vx_req_aux_global_monitor_keyboard_mouse_t vx_req_aux_global_monitor_keyboard_mouse_tVar, long j2);

    public static final native String vx_req_aux_global_monitor_keyboard_mouse_t_name_get(long j, vx_req_aux_global_monitor_keyboard_mouse_t vx_req_aux_global_monitor_keyboard_mouse_tVar);

    public static final native void vx_req_aux_global_monitor_keyboard_mouse_t_name_set(long j, vx_req_aux_global_monitor_keyboard_mouse_t vx_req_aux_global_monitor_keyboard_mouse_tVar, String str);

    public static final native void vx_req_aux_global_monitor_keyboard_mouse_t_set_codes_item(long j, vx_req_aux_global_monitor_keyboard_mouse_t vx_req_aux_global_monitor_keyboard_mouse_tVar, int i, int i2);

    public static final native void vx_req_aux_notify_application_state_change_create(long j);

    public static final native long vx_req_aux_notify_application_state_change_t_base_get(long j, vx_req_aux_notify_application_state_change_t vx_req_aux_notify_application_state_change_tVar);

    public static final native void vx_req_aux_notify_application_state_change_t_base_set(long j, vx_req_aux_notify_application_state_change_t vx_req_aux_notify_application_state_change_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_aux_notify_application_state_change_t_notification_type_get(long j, vx_req_aux_notify_application_state_change_t vx_req_aux_notify_application_state_change_tVar);

    public static final native void vx_req_aux_notify_application_state_change_t_notification_type_set(long j, vx_req_aux_notify_application_state_change_t vx_req_aux_notify_application_state_change_tVar, int i);

    public static final native void vx_req_aux_play_audio_buffer_create(long j);

    public static final native String vx_req_aux_play_audio_buffer_t_account_handle_get(long j, vx_req_aux_play_audio_buffer_t vx_req_aux_play_audio_buffer_tVar);

    public static final native void vx_req_aux_play_audio_buffer_t_account_handle_set(long j, vx_req_aux_play_audio_buffer_t vx_req_aux_play_audio_buffer_tVar, String str);

    public static final native long vx_req_aux_play_audio_buffer_t_base_get(long j, vx_req_aux_play_audio_buffer_t vx_req_aux_play_audio_buffer_tVar);

    public static final native void vx_req_aux_play_audio_buffer_t_base_set(long j, vx_req_aux_play_audio_buffer_t vx_req_aux_play_audio_buffer_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_aux_play_audio_buffer_t_font_delta_get(long j, vx_req_aux_play_audio_buffer_t vx_req_aux_play_audio_buffer_tVar);

    public static final native void vx_req_aux_play_audio_buffer_t_font_delta_set(long j, vx_req_aux_play_audio_buffer_t vx_req_aux_play_audio_buffer_tVar, String str);

    public static final native int vx_req_aux_play_audio_buffer_t_template_font_id_get(long j, vx_req_aux_play_audio_buffer_t vx_req_aux_play_audio_buffer_tVar);

    public static final native void vx_req_aux_play_audio_buffer_t_template_font_id_set(long j, vx_req_aux_play_audio_buffer_t vx_req_aux_play_audio_buffer_tVar, int i);

    public static final native void vx_req_aux_reactivate_account_create(long j);

    public static final native long vx_req_aux_reactivate_account_t_base_get(long j, vx_req_aux_reactivate_account_t vx_req_aux_reactivate_account_tVar);

    public static final native void vx_req_aux_reactivate_account_t_base_set(long j, vx_req_aux_reactivate_account_t vx_req_aux_reactivate_account_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native long vx_req_aux_reactivate_account_t_credentials_get(long j, vx_req_aux_reactivate_account_t vx_req_aux_reactivate_account_tVar);

    public static final native void vx_req_aux_reactivate_account_t_credentials_set(long j, vx_req_aux_reactivate_account_t vx_req_aux_reactivate_account_tVar, long j2, vx_generic_credentials vx_generic_credentialsVar);

    public static final native String vx_req_aux_reactivate_account_t_user_name_get(long j, vx_req_aux_reactivate_account_t vx_req_aux_reactivate_account_tVar);

    public static final native void vx_req_aux_reactivate_account_t_user_name_set(long j, vx_req_aux_reactivate_account_t vx_req_aux_reactivate_account_tVar, String str);

    public static final native void vx_req_aux_render_audio_modify_create(long j);

    public static final native long vx_req_aux_render_audio_modify_t_base_get(long j, vx_req_aux_render_audio_modify_t vx_req_aux_render_audio_modify_tVar);

    public static final native void vx_req_aux_render_audio_modify_t_base_set(long j, vx_req_aux_render_audio_modify_t vx_req_aux_render_audio_modify_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_aux_render_audio_modify_t_font_str_get(long j, vx_req_aux_render_audio_modify_t vx_req_aux_render_audio_modify_tVar);

    public static final native void vx_req_aux_render_audio_modify_t_font_str_set(long j, vx_req_aux_render_audio_modify_t vx_req_aux_render_audio_modify_tVar, String str);

    public static final native void vx_req_aux_render_audio_start_create(long j);

    public static final native long vx_req_aux_render_audio_start_t_base_get(long j, vx_req_aux_render_audio_start_t vx_req_aux_render_audio_start_tVar);

    public static final native void vx_req_aux_render_audio_start_t_base_set(long j, vx_req_aux_render_audio_start_t vx_req_aux_render_audio_start_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_aux_render_audio_start_t_loop_get(long j, vx_req_aux_render_audio_start_t vx_req_aux_render_audio_start_tVar);

    public static final native void vx_req_aux_render_audio_start_t_loop_set(long j, vx_req_aux_render_audio_start_t vx_req_aux_render_audio_start_tVar, int i);

    public static final native String vx_req_aux_render_audio_start_t_path_get(long j, vx_req_aux_render_audio_start_t vx_req_aux_render_audio_start_tVar);

    public static final native void vx_req_aux_render_audio_start_t_path_set(long j, vx_req_aux_render_audio_start_t vx_req_aux_render_audio_start_tVar, String str);

    public static final native String vx_req_aux_render_audio_start_t_sound_file_path_get(long j, vx_req_aux_render_audio_start_t vx_req_aux_render_audio_start_tVar);

    public static final native void vx_req_aux_render_audio_start_t_sound_file_path_set(long j, vx_req_aux_render_audio_start_t vx_req_aux_render_audio_start_tVar, String str);

    public static final native void vx_req_aux_render_audio_stop_create(long j);

    public static final native long vx_req_aux_render_audio_stop_t_base_get(long j, vx_req_aux_render_audio_stop_t vx_req_aux_render_audio_stop_tVar);

    public static final native void vx_req_aux_render_audio_stop_t_base_set(long j, vx_req_aux_render_audio_stop_t vx_req_aux_render_audio_stop_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_aux_reset_password_create(long j);

    public static final native long vx_req_aux_reset_password_t_base_get(long j, vx_req_aux_reset_password_t vx_req_aux_reset_password_tVar);

    public static final native void vx_req_aux_reset_password_t_base_set(long j, vx_req_aux_reset_password_t vx_req_aux_reset_password_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_aux_reset_password_t_server_url_get(long j, vx_req_aux_reset_password_t vx_req_aux_reset_password_tVar);

    public static final native void vx_req_aux_reset_password_t_server_url_set(long j, vx_req_aux_reset_password_t vx_req_aux_reset_password_tVar, String str);

    public static final native String vx_req_aux_reset_password_t_user_email_get(long j, vx_req_aux_reset_password_t vx_req_aux_reset_password_tVar);

    public static final native void vx_req_aux_reset_password_t_user_email_set(long j, vx_req_aux_reset_password_t vx_req_aux_reset_password_tVar, String str);

    public static final native String vx_req_aux_reset_password_t_user_uri_get(long j, vx_req_aux_reset_password_t vx_req_aux_reset_password_tVar);

    public static final native void vx_req_aux_reset_password_t_user_uri_set(long j, vx_req_aux_reset_password_t vx_req_aux_reset_password_tVar, String str);

    public static final native void vx_req_aux_set_capture_device_create(long j);

    public static final native long vx_req_aux_set_capture_device_t_base_get(long j, vx_req_aux_set_capture_device_t vx_req_aux_set_capture_device_tVar);

    public static final native void vx_req_aux_set_capture_device_t_base_set(long j, vx_req_aux_set_capture_device_t vx_req_aux_set_capture_device_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_aux_set_capture_device_t_capture_device_specifier_get(long j, vx_req_aux_set_capture_device_t vx_req_aux_set_capture_device_tVar);

    public static final native void vx_req_aux_set_capture_device_t_capture_device_specifier_set(long j, vx_req_aux_set_capture_device_t vx_req_aux_set_capture_device_tVar, String str);

    public static final native void vx_req_aux_set_idle_timeout_create(long j);

    public static final native long vx_req_aux_set_idle_timeout_t_base_get(long j, vx_req_aux_set_idle_timeout_t vx_req_aux_set_idle_timeout_tVar);

    public static final native void vx_req_aux_set_idle_timeout_t_base_set(long j, vx_req_aux_set_idle_timeout_t vx_req_aux_set_idle_timeout_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_aux_set_idle_timeout_t_seconds_get(long j, vx_req_aux_set_idle_timeout_t vx_req_aux_set_idle_timeout_tVar);

    public static final native void vx_req_aux_set_idle_timeout_t_seconds_set(long j, vx_req_aux_set_idle_timeout_t vx_req_aux_set_idle_timeout_tVar, int i);

    public static final native void vx_req_aux_set_mic_level_create(long j);

    public static final native long vx_req_aux_set_mic_level_t_base_get(long j, vx_req_aux_set_mic_level_t vx_req_aux_set_mic_level_tVar);

    public static final native void vx_req_aux_set_mic_level_t_base_set(long j, vx_req_aux_set_mic_level_t vx_req_aux_set_mic_level_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_aux_set_mic_level_t_level_get(long j, vx_req_aux_set_mic_level_t vx_req_aux_set_mic_level_tVar);

    public static final native void vx_req_aux_set_mic_level_t_level_set(long j, vx_req_aux_set_mic_level_t vx_req_aux_set_mic_level_tVar, int i);

    public static final native void vx_req_aux_set_render_device_create(long j);

    public static final native long vx_req_aux_set_render_device_t_base_get(long j, vx_req_aux_set_render_device_t vx_req_aux_set_render_device_tVar);

    public static final native void vx_req_aux_set_render_device_t_base_set(long j, vx_req_aux_set_render_device_t vx_req_aux_set_render_device_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_aux_set_render_device_t_render_device_specifier_get(long j, vx_req_aux_set_render_device_t vx_req_aux_set_render_device_tVar);

    public static final native void vx_req_aux_set_render_device_t_render_device_specifier_set(long j, vx_req_aux_set_render_device_t vx_req_aux_set_render_device_tVar, String str);

    public static final native void vx_req_aux_set_speaker_level_create(long j);

    public static final native long vx_req_aux_set_speaker_level_t_base_get(long j, vx_req_aux_set_speaker_level_t vx_req_aux_set_speaker_level_tVar);

    public static final native void vx_req_aux_set_speaker_level_t_base_set(long j, vx_req_aux_set_speaker_level_t vx_req_aux_set_speaker_level_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_aux_set_speaker_level_t_level_get(long j, vx_req_aux_set_speaker_level_t vx_req_aux_set_speaker_level_tVar);

    public static final native void vx_req_aux_set_speaker_level_t_level_set(long j, vx_req_aux_set_speaker_level_t vx_req_aux_set_speaker_level_tVar, int i);

    public static final native void vx_req_aux_set_vad_properties_create(long j);

    public static final native long vx_req_aux_set_vad_properties_t_base_get(long j, vx_req_aux_set_vad_properties_t vx_req_aux_set_vad_properties_tVar);

    public static final native void vx_req_aux_set_vad_properties_t_base_set(long j, vx_req_aux_set_vad_properties_t vx_req_aux_set_vad_properties_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_aux_set_vad_properties_t_vad_hangover_get(long j, vx_req_aux_set_vad_properties_t vx_req_aux_set_vad_properties_tVar);

    public static final native void vx_req_aux_set_vad_properties_t_vad_hangover_set(long j, vx_req_aux_set_vad_properties_t vx_req_aux_set_vad_properties_tVar, int i);

    public static final native int vx_req_aux_set_vad_properties_t_vad_sensitivity_get(long j, vx_req_aux_set_vad_properties_t vx_req_aux_set_vad_properties_tVar);

    public static final native void vx_req_aux_set_vad_properties_t_vad_sensitivity_set(long j, vx_req_aux_set_vad_properties_t vx_req_aux_set_vad_properties_tVar, int i);

    public static final native void vx_req_aux_start_buffer_capture_create(long j);

    public static final native long vx_req_aux_start_buffer_capture_t_base_get(long j, vx_req_aux_start_buffer_capture_t vx_req_aux_start_buffer_capture_tVar);

    public static final native void vx_req_aux_start_buffer_capture_t_base_set(long j, vx_req_aux_start_buffer_capture_t vx_req_aux_start_buffer_capture_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_base_t_cookie_get(long j, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_base_t_cookie_set(long j, vx_req_base_t vx_req_base_tVar, String str);

    public static final native long vx_req_base_t_message_get(long j, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_base_t_message_set(long j, vx_req_base_t vx_req_base_tVar, long j2, vx_message_base_t vx_message_base_tVar);

    public static final native int vx_req_base_t_type_get(long j, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_base_t_type_set(long j, vx_req_base_t vx_req_base_tVar, int i);

    public static final native long vx_req_base_t_vcookie_get(long j, vx_req_base_t vx_req_base_tVar);

    public static final native void vx_req_base_t_vcookie_set(long j, vx_req_base_t vx_req_base_tVar, long j2);

    public static final native void vx_req_channel_ban_user_create(long j);

    public static final native String vx_req_channel_ban_user_t_account_handle_get(long j, vx_req_channel_ban_user_t vx_req_channel_ban_user_tVar);

    public static final native void vx_req_channel_ban_user_t_account_handle_set(long j, vx_req_channel_ban_user_t vx_req_channel_ban_user_tVar, String str);

    public static final native long vx_req_channel_ban_user_t_base_get(long j, vx_req_channel_ban_user_t vx_req_channel_ban_user_tVar);

    public static final native void vx_req_channel_ban_user_t_base_set(long j, vx_req_channel_ban_user_t vx_req_channel_ban_user_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_channel_ban_user_t_channel_name_get(long j, vx_req_channel_ban_user_t vx_req_channel_ban_user_tVar);

    public static final native void vx_req_channel_ban_user_t_channel_name_set(long j, vx_req_channel_ban_user_t vx_req_channel_ban_user_tVar, String str);

    public static final native String vx_req_channel_ban_user_t_channel_uri_get(long j, vx_req_channel_ban_user_t vx_req_channel_ban_user_tVar);

    public static final native void vx_req_channel_ban_user_t_channel_uri_set(long j, vx_req_channel_ban_user_t vx_req_channel_ban_user_tVar, String str);

    public static final native String vx_req_channel_ban_user_t_participant_uri_get(long j, vx_req_channel_ban_user_t vx_req_channel_ban_user_tVar);

    public static final native void vx_req_channel_ban_user_t_participant_uri_set(long j, vx_req_channel_ban_user_t vx_req_channel_ban_user_tVar, String str);

    public static final native int vx_req_channel_ban_user_t_set_banned_get(long j, vx_req_channel_ban_user_t vx_req_channel_ban_user_tVar);

    public static final native void vx_req_channel_ban_user_t_set_banned_set(long j, vx_req_channel_ban_user_t vx_req_channel_ban_user_tVar, int i);

    public static final native void vx_req_channel_get_banned_users_create(long j);

    public static final native String vx_req_channel_get_banned_users_t_account_handle_get(long j, vx_req_channel_get_banned_users_t vx_req_channel_get_banned_users_tVar);

    public static final native void vx_req_channel_get_banned_users_t_account_handle_set(long j, vx_req_channel_get_banned_users_t vx_req_channel_get_banned_users_tVar, String str);

    public static final native long vx_req_channel_get_banned_users_t_base_get(long j, vx_req_channel_get_banned_users_t vx_req_channel_get_banned_users_tVar);

    public static final native void vx_req_channel_get_banned_users_t_base_set(long j, vx_req_channel_get_banned_users_t vx_req_channel_get_banned_users_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_channel_get_banned_users_t_channel_uri_get(long j, vx_req_channel_get_banned_users_t vx_req_channel_get_banned_users_tVar);

    public static final native void vx_req_channel_get_banned_users_t_channel_uri_set(long j, vx_req_channel_get_banned_users_t vx_req_channel_get_banned_users_tVar, String str);

    public static final native void vx_req_channel_kick_user_create(long j);

    public static final native String vx_req_channel_kick_user_t_account_handle_get(long j, vx_req_channel_kick_user_t vx_req_channel_kick_user_tVar);

    public static final native void vx_req_channel_kick_user_t_account_handle_set(long j, vx_req_channel_kick_user_t vx_req_channel_kick_user_tVar, String str);

    public static final native long vx_req_channel_kick_user_t_base_get(long j, vx_req_channel_kick_user_t vx_req_channel_kick_user_tVar);

    public static final native void vx_req_channel_kick_user_t_base_set(long j, vx_req_channel_kick_user_t vx_req_channel_kick_user_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_channel_kick_user_t_channel_name_get(long j, vx_req_channel_kick_user_t vx_req_channel_kick_user_tVar);

    public static final native void vx_req_channel_kick_user_t_channel_name_set(long j, vx_req_channel_kick_user_t vx_req_channel_kick_user_tVar, String str);

    public static final native String vx_req_channel_kick_user_t_channel_uri_get(long j, vx_req_channel_kick_user_t vx_req_channel_kick_user_tVar);

    public static final native void vx_req_channel_kick_user_t_channel_uri_set(long j, vx_req_channel_kick_user_t vx_req_channel_kick_user_tVar, String str);

    public static final native String vx_req_channel_kick_user_t_participant_uri_get(long j, vx_req_channel_kick_user_t vx_req_channel_kick_user_tVar);

    public static final native void vx_req_channel_kick_user_t_participant_uri_set(long j, vx_req_channel_kick_user_t vx_req_channel_kick_user_tVar, String str);

    public static final native void vx_req_channel_mute_all_users_create(long j);

    public static final native String vx_req_channel_mute_all_users_t_account_handle_get(long j, vx_req_channel_mute_all_users_t vx_req_channel_mute_all_users_tVar);

    public static final native void vx_req_channel_mute_all_users_t_account_handle_set(long j, vx_req_channel_mute_all_users_t vx_req_channel_mute_all_users_tVar, String str);

    public static final native long vx_req_channel_mute_all_users_t_base_get(long j, vx_req_channel_mute_all_users_t vx_req_channel_mute_all_users_tVar);

    public static final native void vx_req_channel_mute_all_users_t_base_set(long j, vx_req_channel_mute_all_users_t vx_req_channel_mute_all_users_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_channel_mute_all_users_t_channel_name_get(long j, vx_req_channel_mute_all_users_t vx_req_channel_mute_all_users_tVar);

    public static final native void vx_req_channel_mute_all_users_t_channel_name_set(long j, vx_req_channel_mute_all_users_t vx_req_channel_mute_all_users_tVar, String str);

    public static final native String vx_req_channel_mute_all_users_t_channel_uri_get(long j, vx_req_channel_mute_all_users_t vx_req_channel_mute_all_users_tVar);

    public static final native void vx_req_channel_mute_all_users_t_channel_uri_set(long j, vx_req_channel_mute_all_users_t vx_req_channel_mute_all_users_tVar, String str);

    public static final native int vx_req_channel_mute_all_users_t_scope_get(long j, vx_req_channel_mute_all_users_t vx_req_channel_mute_all_users_tVar);

    public static final native void vx_req_channel_mute_all_users_t_scope_set(long j, vx_req_channel_mute_all_users_t vx_req_channel_mute_all_users_tVar, int i);

    public static final native int vx_req_channel_mute_all_users_t_set_muted_get(long j, vx_req_channel_mute_all_users_t vx_req_channel_mute_all_users_tVar);

    public static final native void vx_req_channel_mute_all_users_t_set_muted_set(long j, vx_req_channel_mute_all_users_t vx_req_channel_mute_all_users_tVar, int i);

    public static final native void vx_req_channel_mute_user_create(long j);

    public static final native String vx_req_channel_mute_user_t_account_handle_get(long j, vx_req_channel_mute_user_t vx_req_channel_mute_user_tVar);

    public static final native void vx_req_channel_mute_user_t_account_handle_set(long j, vx_req_channel_mute_user_t vx_req_channel_mute_user_tVar, String str);

    public static final native long vx_req_channel_mute_user_t_base_get(long j, vx_req_channel_mute_user_t vx_req_channel_mute_user_tVar);

    public static final native void vx_req_channel_mute_user_t_base_set(long j, vx_req_channel_mute_user_t vx_req_channel_mute_user_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_channel_mute_user_t_channel_name_get(long j, vx_req_channel_mute_user_t vx_req_channel_mute_user_tVar);

    public static final native void vx_req_channel_mute_user_t_channel_name_set(long j, vx_req_channel_mute_user_t vx_req_channel_mute_user_tVar, String str);

    public static final native String vx_req_channel_mute_user_t_channel_uri_get(long j, vx_req_channel_mute_user_t vx_req_channel_mute_user_tVar);

    public static final native void vx_req_channel_mute_user_t_channel_uri_set(long j, vx_req_channel_mute_user_t vx_req_channel_mute_user_tVar, String str);

    public static final native String vx_req_channel_mute_user_t_participant_uri_get(long j, vx_req_channel_mute_user_t vx_req_channel_mute_user_tVar);

    public static final native void vx_req_channel_mute_user_t_participant_uri_set(long j, vx_req_channel_mute_user_t vx_req_channel_mute_user_tVar, String str);

    public static final native int vx_req_channel_mute_user_t_scope_get(long j, vx_req_channel_mute_user_t vx_req_channel_mute_user_tVar);

    public static final native void vx_req_channel_mute_user_t_scope_set(long j, vx_req_channel_mute_user_t vx_req_channel_mute_user_tVar, int i);

    public static final native int vx_req_channel_mute_user_t_set_muted_get(long j, vx_req_channel_mute_user_t vx_req_channel_mute_user_tVar);

    public static final native void vx_req_channel_mute_user_t_set_muted_set(long j, vx_req_channel_mute_user_t vx_req_channel_mute_user_tVar, int i);

    public static final native void vx_req_channel_set_lock_mode_create(long j);

    public static final native String vx_req_channel_set_lock_mode_t_account_handle_get(long j, vx_req_channel_set_lock_mode_t vx_req_channel_set_lock_mode_tVar);

    public static final native void vx_req_channel_set_lock_mode_t_account_handle_set(long j, vx_req_channel_set_lock_mode_t vx_req_channel_set_lock_mode_tVar, String str);

    public static final native long vx_req_channel_set_lock_mode_t_base_get(long j, vx_req_channel_set_lock_mode_t vx_req_channel_set_lock_mode_tVar);

    public static final native void vx_req_channel_set_lock_mode_t_base_set(long j, vx_req_channel_set_lock_mode_t vx_req_channel_set_lock_mode_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_channel_set_lock_mode_t_channel_uri_get(long j, vx_req_channel_set_lock_mode_t vx_req_channel_set_lock_mode_tVar);

    public static final native void vx_req_channel_set_lock_mode_t_channel_uri_set(long j, vx_req_channel_set_lock_mode_t vx_req_channel_set_lock_mode_tVar, String str);

    public static final native int vx_req_channel_set_lock_mode_t_lock_mode_get(long j, vx_req_channel_set_lock_mode_t vx_req_channel_set_lock_mode_tVar);

    public static final native void vx_req_channel_set_lock_mode_t_lock_mode_set(long j, vx_req_channel_set_lock_mode_t vx_req_channel_set_lock_mode_tVar, int i);

    public static final native void vx_req_connector_create_create(long j);

    public static final native String vx_req_connector_create_t_acct_mgmt_server_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_acct_mgmt_server_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, String str);

    public static final native int vx_req_connector_create_t_allow_cross_domain_logins_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_allow_cross_domain_logins_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, int i);

    public static final native String vx_req_connector_create_t_application_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_application_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, String str);

    public static final native int vx_req_connector_create_t_attempt_stun_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_attempt_stun_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, int i);

    public static final native long vx_req_connector_create_t_base_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_base_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_connector_create_t_client_name_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_client_name_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, String str);

    public static final native int vx_req_connector_create_t_default_codec_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_default_codec_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, int i);

    public static final native String vx_req_connector_create_t_http_proxy_server_name_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_http_proxy_server_name_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, String str);

    public static final native int vx_req_connector_create_t_http_proxy_server_port_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_http_proxy_server_port_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, int i);

    public static final native String vx_req_connector_create_t_log_filename_prefix_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_log_filename_prefix_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, String str);

    public static final native String vx_req_connector_create_t_log_filename_suffix_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_log_filename_suffix_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, String str);

    public static final native String vx_req_connector_create_t_log_folder_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_log_folder_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, String str);

    public static final native int vx_req_connector_create_t_log_level_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_log_level_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, int i);

    public static final native int vx_req_connector_create_t_max_calls_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_max_calls_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, int i);

    public static final native int vx_req_connector_create_t_maximum_port_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_maximum_port_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, int i);

    public static final native String vx_req_connector_create_t_media_probe_server_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_media_probe_server_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, String str);

    public static final native int vx_req_connector_create_t_minimum_port_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_minimum_port_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, int i);

    public static final native int vx_req_connector_create_t_mode_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_mode_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, int i);

    public static final native int vx_req_connector_create_t_session_handle_type_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_session_handle_type_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, int i);

    public static final native String vx_req_connector_create_t_user_agent_id_get(long j, vx_req_connector_create_t vx_req_connector_create_tVar);

    public static final native void vx_req_connector_create_t_user_agent_id_set(long j, vx_req_connector_create_t vx_req_connector_create_tVar, String str);

    public static final native void vx_req_connector_get_local_audio_info_create(long j);

    public static final native long vx_req_connector_get_local_audio_info_t_base_get(long j, vx_req_connector_get_local_audio_info_t vx_req_connector_get_local_audio_info_tVar);

    public static final native void vx_req_connector_get_local_audio_info_t_base_set(long j, vx_req_connector_get_local_audio_info_t vx_req_connector_get_local_audio_info_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_connector_get_local_audio_info_t_connector_handle_get(long j, vx_req_connector_get_local_audio_info_t vx_req_connector_get_local_audio_info_tVar);

    public static final native void vx_req_connector_get_local_audio_info_t_connector_handle_set(long j, vx_req_connector_get_local_audio_info_t vx_req_connector_get_local_audio_info_tVar, String str);

    public static final native void vx_req_connector_initiate_shutdown_create(long j);

    public static final native long vx_req_connector_initiate_shutdown_t_base_get(long j, vx_req_connector_initiate_shutdown_t vx_req_connector_initiate_shutdown_tVar);

    public static final native void vx_req_connector_initiate_shutdown_t_base_set(long j, vx_req_connector_initiate_shutdown_t vx_req_connector_initiate_shutdown_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_connector_initiate_shutdown_t_client_name_get(long j, vx_req_connector_initiate_shutdown_t vx_req_connector_initiate_shutdown_tVar);

    public static final native void vx_req_connector_initiate_shutdown_t_client_name_set(long j, vx_req_connector_initiate_shutdown_t vx_req_connector_initiate_shutdown_tVar, String str);

    public static final native String vx_req_connector_initiate_shutdown_t_connector_handle_get(long j, vx_req_connector_initiate_shutdown_t vx_req_connector_initiate_shutdown_tVar);

    public static final native void vx_req_connector_initiate_shutdown_t_connector_handle_set(long j, vx_req_connector_initiate_shutdown_t vx_req_connector_initiate_shutdown_tVar, String str);

    public static final native void vx_req_connector_mute_local_mic_create(long j);

    public static final native long vx_req_connector_mute_local_mic_t_base_get(long j, vx_req_connector_mute_local_mic_t vx_req_connector_mute_local_mic_tVar);

    public static final native void vx_req_connector_mute_local_mic_t_base_set(long j, vx_req_connector_mute_local_mic_t vx_req_connector_mute_local_mic_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_connector_mute_local_mic_t_connector_handle_get(long j, vx_req_connector_mute_local_mic_t vx_req_connector_mute_local_mic_tVar);

    public static final native void vx_req_connector_mute_local_mic_t_connector_handle_set(long j, vx_req_connector_mute_local_mic_t vx_req_connector_mute_local_mic_tVar, String str);

    public static final native int vx_req_connector_mute_local_mic_t_mute_level_get(long j, vx_req_connector_mute_local_mic_t vx_req_connector_mute_local_mic_tVar);

    public static final native void vx_req_connector_mute_local_mic_t_mute_level_set(long j, vx_req_connector_mute_local_mic_t vx_req_connector_mute_local_mic_tVar, int i);

    public static final native void vx_req_connector_mute_local_speaker_create(long j);

    public static final native long vx_req_connector_mute_local_speaker_t_base_get(long j, vx_req_connector_mute_local_speaker_t vx_req_connector_mute_local_speaker_tVar);

    public static final native void vx_req_connector_mute_local_speaker_t_base_set(long j, vx_req_connector_mute_local_speaker_t vx_req_connector_mute_local_speaker_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_connector_mute_local_speaker_t_connector_handle_get(long j, vx_req_connector_mute_local_speaker_t vx_req_connector_mute_local_speaker_tVar);

    public static final native void vx_req_connector_mute_local_speaker_t_connector_handle_set(long j, vx_req_connector_mute_local_speaker_t vx_req_connector_mute_local_speaker_tVar, String str);

    public static final native int vx_req_connector_mute_local_speaker_t_mute_level_get(long j, vx_req_connector_mute_local_speaker_t vx_req_connector_mute_local_speaker_tVar);

    public static final native void vx_req_connector_mute_local_speaker_t_mute_level_set(long j, vx_req_connector_mute_local_speaker_t vx_req_connector_mute_local_speaker_tVar, int i);

    public static final native void vx_req_connector_set_local_mic_volume_create(long j);

    public static final native long vx_req_connector_set_local_mic_volume_t_base_get(long j, vx_req_connector_set_local_mic_volume_t vx_req_connector_set_local_mic_volume_tVar);

    public static final native void vx_req_connector_set_local_mic_volume_t_base_set(long j, vx_req_connector_set_local_mic_volume_t vx_req_connector_set_local_mic_volume_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_connector_set_local_mic_volume_t_connector_handle_get(long j, vx_req_connector_set_local_mic_volume_t vx_req_connector_set_local_mic_volume_tVar);

    public static final native void vx_req_connector_set_local_mic_volume_t_connector_handle_set(long j, vx_req_connector_set_local_mic_volume_t vx_req_connector_set_local_mic_volume_tVar, String str);

    public static final native int vx_req_connector_set_local_mic_volume_t_volume_get(long j, vx_req_connector_set_local_mic_volume_t vx_req_connector_set_local_mic_volume_tVar);

    public static final native void vx_req_connector_set_local_mic_volume_t_volume_set(long j, vx_req_connector_set_local_mic_volume_t vx_req_connector_set_local_mic_volume_tVar, int i);

    public static final native void vx_req_connector_set_local_speaker_volume_create(long j);

    public static final native long vx_req_connector_set_local_speaker_volume_t_base_get(long j, vx_req_connector_set_local_speaker_volume_t vx_req_connector_set_local_speaker_volume_tVar);

    public static final native void vx_req_connector_set_local_speaker_volume_t_base_set(long j, vx_req_connector_set_local_speaker_volume_t vx_req_connector_set_local_speaker_volume_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_connector_set_local_speaker_volume_t_connector_handle_get(long j, vx_req_connector_set_local_speaker_volume_t vx_req_connector_set_local_speaker_volume_tVar);

    public static final native void vx_req_connector_set_local_speaker_volume_t_connector_handle_set(long j, vx_req_connector_set_local_speaker_volume_t vx_req_connector_set_local_speaker_volume_tVar, String str);

    public static final native int vx_req_connector_set_local_speaker_volume_t_volume_get(long j, vx_req_connector_set_local_speaker_volume_t vx_req_connector_set_local_speaker_volume_tVar);

    public static final native void vx_req_connector_set_local_speaker_volume_t_volume_set(long j, vx_req_connector_set_local_speaker_volume_t vx_req_connector_set_local_speaker_volume_tVar, int i);

    public static final native void vx_req_session_channel_invite_user_create(long j);

    public static final native long vx_req_session_channel_invite_user_t_base_get(long j, vx_req_session_channel_invite_user_t vx_req_session_channel_invite_user_tVar);

    public static final native void vx_req_session_channel_invite_user_t_base_set(long j, vx_req_session_channel_invite_user_t vx_req_session_channel_invite_user_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_session_channel_invite_user_t_participant_uri_get(long j, vx_req_session_channel_invite_user_t vx_req_session_channel_invite_user_tVar);

    public static final native void vx_req_session_channel_invite_user_t_participant_uri_set(long j, vx_req_session_channel_invite_user_t vx_req_session_channel_invite_user_tVar, String str);

    public static final native String vx_req_session_channel_invite_user_t_session_handle_get(long j, vx_req_session_channel_invite_user_t vx_req_session_channel_invite_user_tVar);

    public static final native void vx_req_session_channel_invite_user_t_session_handle_set(long j, vx_req_session_channel_invite_user_t vx_req_session_channel_invite_user_tVar, String str);

    public static final native void vx_req_session_create_create(long j);

    public static final native String vx_req_session_create_t_account_handle_get(long j, vx_req_session_create_t vx_req_session_create_tVar);

    public static final native void vx_req_session_create_t_account_handle_set(long j, vx_req_session_create_t vx_req_session_create_tVar, String str);

    public static final native String vx_req_session_create_t_alias_username_get(long j, vx_req_session_create_t vx_req_session_create_tVar);

    public static final native void vx_req_session_create_t_alias_username_set(long j, vx_req_session_create_t vx_req_session_create_tVar, String str);

    public static final native long vx_req_session_create_t_base_get(long j, vx_req_session_create_t vx_req_session_create_tVar);

    public static final native void vx_req_session_create_t_base_set(long j, vx_req_session_create_t vx_req_session_create_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_session_create_t_connect_audio_get(long j, vx_req_session_create_t vx_req_session_create_tVar);

    public static final native void vx_req_session_create_t_connect_audio_set(long j, vx_req_session_create_t vx_req_session_create_tVar, int i);

    public static final native int vx_req_session_create_t_connect_text_get(long j, vx_req_session_create_t vx_req_session_create_tVar);

    public static final native void vx_req_session_create_t_connect_text_set(long j, vx_req_session_create_t vx_req_session_create_tVar, int i);

    public static final native int vx_req_session_create_t_jitter_compensation_get(long j, vx_req_session_create_t vx_req_session_create_tVar);

    public static final native void vx_req_session_create_t_jitter_compensation_set(long j, vx_req_session_create_t vx_req_session_create_tVar, int i);

    public static final native int vx_req_session_create_t_join_audio_get(long j, vx_req_session_create_t vx_req_session_create_tVar);

    public static final native void vx_req_session_create_t_join_audio_set(long j, vx_req_session_create_t vx_req_session_create_tVar, int i);

    public static final native int vx_req_session_create_t_join_text_get(long j, vx_req_session_create_t vx_req_session_create_tVar);

    public static final native void vx_req_session_create_t_join_text_set(long j, vx_req_session_create_t vx_req_session_create_tVar, int i);

    public static final native String vx_req_session_create_t_name_get(long j, vx_req_session_create_t vx_req_session_create_tVar);

    public static final native void vx_req_session_create_t_name_set(long j, vx_req_session_create_t vx_req_session_create_tVar, String str);

    public static final native String vx_req_session_create_t_password_get(long j, vx_req_session_create_t vx_req_session_create_tVar);

    public static final native int vx_req_session_create_t_password_hash_algorithm_get(long j, vx_req_session_create_t vx_req_session_create_tVar);

    public static final native void vx_req_session_create_t_password_hash_algorithm_set(long j, vx_req_session_create_t vx_req_session_create_tVar, int i);

    public static final native void vx_req_session_create_t_password_set(long j, vx_req_session_create_t vx_req_session_create_tVar, String str);

    public static final native int vx_req_session_create_t_session_font_id_get(long j, vx_req_session_create_t vx_req_session_create_tVar);

    public static final native void vx_req_session_create_t_session_font_id_set(long j, vx_req_session_create_t vx_req_session_create_tVar, int i);

    public static final native String vx_req_session_create_t_uri_get(long j, vx_req_session_create_t vx_req_session_create_tVar);

    public static final native void vx_req_session_create_t_uri_set(long j, vx_req_session_create_t vx_req_session_create_tVar, String str);

    public static final native void vx_req_session_media_connect_create(long j);

    public static final native long vx_req_session_media_connect_t_base_get(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar);

    public static final native void vx_req_session_media_connect_t_base_set(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_session_media_connect_t_capture_device_id_get(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar);

    public static final native void vx_req_session_media_connect_t_capture_device_id_set(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar, String str);

    public static final native int vx_req_session_media_connect_t_jitter_compensation_get(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar);

    public static final native void vx_req_session_media_connect_t_jitter_compensation_set(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar, int i);

    public static final native int vx_req_session_media_connect_t_loop_mode_duration_seconds_get(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar);

    public static final native void vx_req_session_media_connect_t_loop_mode_duration_seconds_set(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar, int i);

    public static final native int vx_req_session_media_connect_t_media_get(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar);

    public static final native void vx_req_session_media_connect_t_media_set(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar, int i);

    public static final native String vx_req_session_media_connect_t_render_device_id_get(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar);

    public static final native void vx_req_session_media_connect_t_render_device_id_set(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar, String str);

    public static final native int vx_req_session_media_connect_t_session_font_id_get(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar);

    public static final native void vx_req_session_media_connect_t_session_font_id_set(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar, int i);

    public static final native String vx_req_session_media_connect_t_session_handle_get(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar);

    public static final native void vx_req_session_media_connect_t_session_handle_set(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar, String str);

    public static final native String vx_req_session_media_connect_t_sessiongroup_handle_get(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar);

    public static final native void vx_req_session_media_connect_t_sessiongroup_handle_set(long j, vx_req_session_media_connect_t vx_req_session_media_connect_tVar, String str);

    public static final native void vx_req_session_media_disconnect_create(long j);

    public static final native long vx_req_session_media_disconnect_t_base_get(long j, vx_req_session_media_disconnect_t vx_req_session_media_disconnect_tVar);

    public static final native void vx_req_session_media_disconnect_t_base_set(long j, vx_req_session_media_disconnect_t vx_req_session_media_disconnect_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_session_media_disconnect_t_media_get(long j, vx_req_session_media_disconnect_t vx_req_session_media_disconnect_tVar);

    public static final native void vx_req_session_media_disconnect_t_media_set(long j, vx_req_session_media_disconnect_t vx_req_session_media_disconnect_tVar, int i);

    public static final native String vx_req_session_media_disconnect_t_session_handle_get(long j, vx_req_session_media_disconnect_t vx_req_session_media_disconnect_tVar);

    public static final native void vx_req_session_media_disconnect_t_session_handle_set(long j, vx_req_session_media_disconnect_t vx_req_session_media_disconnect_tVar, String str);

    public static final native String vx_req_session_media_disconnect_t_sessiongroup_handle_get(long j, vx_req_session_media_disconnect_t vx_req_session_media_disconnect_tVar);

    public static final native void vx_req_session_media_disconnect_t_sessiongroup_handle_set(long j, vx_req_session_media_disconnect_t vx_req_session_media_disconnect_tVar, String str);

    public static final native int vx_req_session_media_disconnect_t_termination_status_get(long j, vx_req_session_media_disconnect_t vx_req_session_media_disconnect_tVar);

    public static final native void vx_req_session_media_disconnect_t_termination_status_set(long j, vx_req_session_media_disconnect_t vx_req_session_media_disconnect_tVar, int i);

    public static final native void vx_req_session_mute_local_speaker_create(long j);

    public static final native long vx_req_session_mute_local_speaker_t_base_get(long j, vx_req_session_mute_local_speaker_t vx_req_session_mute_local_speaker_tVar);

    public static final native void vx_req_session_mute_local_speaker_t_base_set(long j, vx_req_session_mute_local_speaker_t vx_req_session_mute_local_speaker_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_session_mute_local_speaker_t_mute_level_get(long j, vx_req_session_mute_local_speaker_t vx_req_session_mute_local_speaker_tVar);

    public static final native void vx_req_session_mute_local_speaker_t_mute_level_set(long j, vx_req_session_mute_local_speaker_t vx_req_session_mute_local_speaker_tVar, int i);

    public static final native int vx_req_session_mute_local_speaker_t_scope_get(long j, vx_req_session_mute_local_speaker_t vx_req_session_mute_local_speaker_tVar);

    public static final native void vx_req_session_mute_local_speaker_t_scope_set(long j, vx_req_session_mute_local_speaker_t vx_req_session_mute_local_speaker_tVar, int i);

    public static final native String vx_req_session_mute_local_speaker_t_session_handle_get(long j, vx_req_session_mute_local_speaker_t vx_req_session_mute_local_speaker_tVar);

    public static final native void vx_req_session_mute_local_speaker_t_session_handle_set(long j, vx_req_session_mute_local_speaker_t vx_req_session_mute_local_speaker_tVar, String str);

    public static final native void vx_req_session_send_dtmf_create(long j);

    public static final native long vx_req_session_send_dtmf_t_base_get(long j, vx_req_session_send_dtmf_t vx_req_session_send_dtmf_tVar);

    public static final native void vx_req_session_send_dtmf_t_base_set(long j, vx_req_session_send_dtmf_t vx_req_session_send_dtmf_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_session_send_dtmf_t_dtmf_type_get(long j, vx_req_session_send_dtmf_t vx_req_session_send_dtmf_tVar);

    public static final native void vx_req_session_send_dtmf_t_dtmf_type_set(long j, vx_req_session_send_dtmf_t vx_req_session_send_dtmf_tVar, int i);

    public static final native String vx_req_session_send_dtmf_t_session_handle_get(long j, vx_req_session_send_dtmf_t vx_req_session_send_dtmf_tVar);

    public static final native void vx_req_session_send_dtmf_t_session_handle_set(long j, vx_req_session_send_dtmf_t vx_req_session_send_dtmf_tVar, String str);

    public static final native void vx_req_session_send_message_create(long j);

    public static final native long vx_req_session_send_message_t_base_get(long j, vx_req_session_send_message_t vx_req_session_send_message_tVar);

    public static final native void vx_req_session_send_message_t_base_set(long j, vx_req_session_send_message_t vx_req_session_send_message_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_session_send_message_t_message_body_get(long j, vx_req_session_send_message_t vx_req_session_send_message_tVar);

    public static final native void vx_req_session_send_message_t_message_body_set(long j, vx_req_session_send_message_t vx_req_session_send_message_tVar, String str);

    public static final native String vx_req_session_send_message_t_message_header_get(long j, vx_req_session_send_message_t vx_req_session_send_message_tVar);

    public static final native void vx_req_session_send_message_t_message_header_set(long j, vx_req_session_send_message_t vx_req_session_send_message_tVar, String str);

    public static final native String vx_req_session_send_message_t_session_handle_get(long j, vx_req_session_send_message_t vx_req_session_send_message_tVar);

    public static final native void vx_req_session_send_message_t_session_handle_set(long j, vx_req_session_send_message_t vx_req_session_send_message_tVar, String str);

    public static final native void vx_req_session_send_notification_create(long j);

    public static final native long vx_req_session_send_notification_t_base_get(long j, vx_req_session_send_notification_t vx_req_session_send_notification_tVar);

    public static final native void vx_req_session_send_notification_t_base_set(long j, vx_req_session_send_notification_t vx_req_session_send_notification_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_session_send_notification_t_notification_type_get(long j, vx_req_session_send_notification_t vx_req_session_send_notification_tVar);

    public static final native void vx_req_session_send_notification_t_notification_type_set(long j, vx_req_session_send_notification_t vx_req_session_send_notification_tVar, int i);

    public static final native String vx_req_session_send_notification_t_session_handle_get(long j, vx_req_session_send_notification_t vx_req_session_send_notification_tVar);

    public static final native void vx_req_session_send_notification_t_session_handle_set(long j, vx_req_session_send_notification_t vx_req_session_send_notification_tVar, String str);

    public static final native void vx_req_session_set_3d_position_create(long j);

    public static final native long vx_req_session_set_3d_position_t_base_get(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar);

    public static final native void vx_req_session_set_3d_position_t_base_set(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native double vx_req_session_set_3d_position_t_get_listener_at_orientation_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i);

    public static final native double vx_req_session_set_3d_position_t_get_listener_left_orientation_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i);

    public static final native double vx_req_session_set_3d_position_t_get_listener_position_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i);

    public static final native double vx_req_session_set_3d_position_t_get_listener_up_orientation_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i);

    public static final native double vx_req_session_set_3d_position_t_get_listener_velocity_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i);

    public static final native double vx_req_session_set_3d_position_t_get_speaker_at_orientation_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i);

    public static final native double vx_req_session_set_3d_position_t_get_speaker_left_orientation_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i);

    public static final native double vx_req_session_set_3d_position_t_get_speaker_position_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i);

    public static final native double vx_req_session_set_3d_position_t_get_speaker_up_orientation_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i);

    public static final native double vx_req_session_set_3d_position_t_get_speaker_velocity_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i);

    public static final native long vx_req_session_set_3d_position_t_listener_at_orientation_get(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar);

    public static final native void vx_req_session_set_3d_position_t_listener_at_orientation_set(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, long j2);

    public static final native long vx_req_session_set_3d_position_t_listener_left_orientation_get(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar);

    public static final native void vx_req_session_set_3d_position_t_listener_left_orientation_set(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, long j2);

    public static final native long vx_req_session_set_3d_position_t_listener_position_get(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar);

    public static final native void vx_req_session_set_3d_position_t_listener_position_set(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, long j2);

    public static final native long vx_req_session_set_3d_position_t_listener_up_orientation_get(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar);

    public static final native void vx_req_session_set_3d_position_t_listener_up_orientation_set(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, long j2);

    public static final native long vx_req_session_set_3d_position_t_listener_velocity_get(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar);

    public static final native void vx_req_session_set_3d_position_t_listener_velocity_set(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, long j2);

    public static final native int vx_req_session_set_3d_position_t_req_disposition_type_get(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar);

    public static final native void vx_req_session_set_3d_position_t_req_disposition_type_set(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i);

    public static final native String vx_req_session_set_3d_position_t_session_handle_get(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar);

    public static final native void vx_req_session_set_3d_position_t_session_handle_set(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, String str);

    public static final native void vx_req_session_set_3d_position_t_set_listener_at_orientation_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i, double d);

    public static final native void vx_req_session_set_3d_position_t_set_listener_left_orientation_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i, double d);

    public static final native void vx_req_session_set_3d_position_t_set_listener_position_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i, double d);

    public static final native void vx_req_session_set_3d_position_t_set_listener_up_orientation_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i, double d);

    public static final native void vx_req_session_set_3d_position_t_set_listener_velocity_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i, double d);

    public static final native void vx_req_session_set_3d_position_t_set_speaker_at_orientation_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i, double d);

    public static final native void vx_req_session_set_3d_position_t_set_speaker_left_orientation_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i, double d);

    public static final native void vx_req_session_set_3d_position_t_set_speaker_position_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i, double d);

    public static final native void vx_req_session_set_3d_position_t_set_speaker_up_orientation_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i, double d);

    public static final native void vx_req_session_set_3d_position_t_set_speaker_velocity_item(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i, double d);

    public static final native long vx_req_session_set_3d_position_t_speaker_at_orientation_get(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar);

    public static final native void vx_req_session_set_3d_position_t_speaker_at_orientation_set(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, long j2);

    public static final native long vx_req_session_set_3d_position_t_speaker_left_orientation_get(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar);

    public static final native void vx_req_session_set_3d_position_t_speaker_left_orientation_set(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, long j2);

    public static final native long vx_req_session_set_3d_position_t_speaker_position_get(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar);

    public static final native void vx_req_session_set_3d_position_t_speaker_position_set(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, long j2);

    public static final native long vx_req_session_set_3d_position_t_speaker_up_orientation_get(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar);

    public static final native void vx_req_session_set_3d_position_t_speaker_up_orientation_set(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, long j2);

    public static final native long vx_req_session_set_3d_position_t_speaker_velocity_get(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar);

    public static final native void vx_req_session_set_3d_position_t_speaker_velocity_set(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, long j2);

    public static final native int vx_req_session_set_3d_position_t_type_get(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar);

    public static final native void vx_req_session_set_3d_position_t_type_set(long j, vx_req_session_set_3d_position_t vx_req_session_set_3d_position_tVar, int i);

    public static final native void vx_req_session_set_local_speaker_volume_create(long j);

    public static final native long vx_req_session_set_local_speaker_volume_t_base_get(long j, vx_req_session_set_local_speaker_volume_t vx_req_session_set_local_speaker_volume_tVar);

    public static final native void vx_req_session_set_local_speaker_volume_t_base_set(long j, vx_req_session_set_local_speaker_volume_t vx_req_session_set_local_speaker_volume_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_session_set_local_speaker_volume_t_session_handle_get(long j, vx_req_session_set_local_speaker_volume_t vx_req_session_set_local_speaker_volume_tVar);

    public static final native void vx_req_session_set_local_speaker_volume_t_session_handle_set(long j, vx_req_session_set_local_speaker_volume_t vx_req_session_set_local_speaker_volume_tVar, String str);

    public static final native int vx_req_session_set_local_speaker_volume_t_volume_get(long j, vx_req_session_set_local_speaker_volume_t vx_req_session_set_local_speaker_volume_tVar);

    public static final native void vx_req_session_set_local_speaker_volume_t_volume_set(long j, vx_req_session_set_local_speaker_volume_t vx_req_session_set_local_speaker_volume_tVar, int i);

    public static final native void vx_req_session_set_participant_mute_for_me_create(long j);

    public static final native long vx_req_session_set_participant_mute_for_me_t_base_get(long j, vx_req_session_set_participant_mute_for_me_t vx_req_session_set_participant_mute_for_me_tVar);

    public static final native void vx_req_session_set_participant_mute_for_me_t_base_set(long j, vx_req_session_set_participant_mute_for_me_t vx_req_session_set_participant_mute_for_me_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_session_set_participant_mute_for_me_t_mute_get(long j, vx_req_session_set_participant_mute_for_me_t vx_req_session_set_participant_mute_for_me_tVar);

    public static final native void vx_req_session_set_participant_mute_for_me_t_mute_set(long j, vx_req_session_set_participant_mute_for_me_t vx_req_session_set_participant_mute_for_me_tVar, int i);

    public static final native String vx_req_session_set_participant_mute_for_me_t_participant_uri_get(long j, vx_req_session_set_participant_mute_for_me_t vx_req_session_set_participant_mute_for_me_tVar);

    public static final native void vx_req_session_set_participant_mute_for_me_t_participant_uri_set(long j, vx_req_session_set_participant_mute_for_me_t vx_req_session_set_participant_mute_for_me_tVar, String str);

    public static final native int vx_req_session_set_participant_mute_for_me_t_scope_get(long j, vx_req_session_set_participant_mute_for_me_t vx_req_session_set_participant_mute_for_me_tVar);

    public static final native void vx_req_session_set_participant_mute_for_me_t_scope_set(long j, vx_req_session_set_participant_mute_for_me_t vx_req_session_set_participant_mute_for_me_tVar, int i);

    public static final native String vx_req_session_set_participant_mute_for_me_t_session_handle_get(long j, vx_req_session_set_participant_mute_for_me_t vx_req_session_set_participant_mute_for_me_tVar);

    public static final native void vx_req_session_set_participant_mute_for_me_t_session_handle_set(long j, vx_req_session_set_participant_mute_for_me_t vx_req_session_set_participant_mute_for_me_tVar, String str);

    public static final native void vx_req_session_set_participant_volume_for_me_create(long j);

    public static final native long vx_req_session_set_participant_volume_for_me_t_base_get(long j, vx_req_session_set_participant_volume_for_me_t vx_req_session_set_participant_volume_for_me_tVar);

    public static final native void vx_req_session_set_participant_volume_for_me_t_base_set(long j, vx_req_session_set_participant_volume_for_me_t vx_req_session_set_participant_volume_for_me_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_session_set_participant_volume_for_me_t_participant_uri_get(long j, vx_req_session_set_participant_volume_for_me_t vx_req_session_set_participant_volume_for_me_tVar);

    public static final native void vx_req_session_set_participant_volume_for_me_t_participant_uri_set(long j, vx_req_session_set_participant_volume_for_me_t vx_req_session_set_participant_volume_for_me_tVar, String str);

    public static final native String vx_req_session_set_participant_volume_for_me_t_session_handle_get(long j, vx_req_session_set_participant_volume_for_me_t vx_req_session_set_participant_volume_for_me_tVar);

    public static final native void vx_req_session_set_participant_volume_for_me_t_session_handle_set(long j, vx_req_session_set_participant_volume_for_me_t vx_req_session_set_participant_volume_for_me_tVar, String str);

    public static final native int vx_req_session_set_participant_volume_for_me_t_volume_get(long j, vx_req_session_set_participant_volume_for_me_t vx_req_session_set_participant_volume_for_me_tVar);

    public static final native void vx_req_session_set_participant_volume_for_me_t_volume_set(long j, vx_req_session_set_participant_volume_for_me_t vx_req_session_set_participant_volume_for_me_tVar, int i);

    public static final native void vx_req_session_set_voice_font_create(long j);

    public static final native long vx_req_session_set_voice_font_t_base_get(long j, vx_req_session_set_voice_font_t vx_req_session_set_voice_font_tVar);

    public static final native void vx_req_session_set_voice_font_t_base_set(long j, vx_req_session_set_voice_font_t vx_req_session_set_voice_font_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_session_set_voice_font_t_session_font_id_get(long j, vx_req_session_set_voice_font_t vx_req_session_set_voice_font_tVar);

    public static final native void vx_req_session_set_voice_font_t_session_font_id_set(long j, vx_req_session_set_voice_font_t vx_req_session_set_voice_font_tVar, int i);

    public static final native String vx_req_session_set_voice_font_t_session_handle_get(long j, vx_req_session_set_voice_font_t vx_req_session_set_voice_font_tVar);

    public static final native void vx_req_session_set_voice_font_t_session_handle_set(long j, vx_req_session_set_voice_font_t vx_req_session_set_voice_font_tVar, String str);

    public static final native void vx_req_session_terminate_create(long j);

    public static final native long vx_req_session_terminate_t_base_get(long j, vx_req_session_terminate_t vx_req_session_terminate_tVar);

    public static final native void vx_req_session_terminate_t_base_set(long j, vx_req_session_terminate_t vx_req_session_terminate_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_session_terminate_t_session_handle_get(long j, vx_req_session_terminate_t vx_req_session_terminate_tVar);

    public static final native void vx_req_session_terminate_t_session_handle_set(long j, vx_req_session_terminate_t vx_req_session_terminate_tVar, String str);

    public static final native void vx_req_session_text_connect_create(long j);

    public static final native long vx_req_session_text_connect_t_base_get(long j, vx_req_session_text_connect_t vx_req_session_text_connect_tVar);

    public static final native void vx_req_session_text_connect_t_base_set(long j, vx_req_session_text_connect_t vx_req_session_text_connect_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_session_text_connect_t_session_handle_get(long j, vx_req_session_text_connect_t vx_req_session_text_connect_tVar);

    public static final native void vx_req_session_text_connect_t_session_handle_set(long j, vx_req_session_text_connect_t vx_req_session_text_connect_tVar, String str);

    public static final native String vx_req_session_text_connect_t_sessiongroup_handle_get(long j, vx_req_session_text_connect_t vx_req_session_text_connect_tVar);

    public static final native void vx_req_session_text_connect_t_sessiongroup_handle_set(long j, vx_req_session_text_connect_t vx_req_session_text_connect_tVar, String str);

    public static final native void vx_req_session_text_disconnect_create(long j);

    public static final native long vx_req_session_text_disconnect_t_base_get(long j, vx_req_session_text_disconnect_t vx_req_session_text_disconnect_tVar);

    public static final native void vx_req_session_text_disconnect_t_base_set(long j, vx_req_session_text_disconnect_t vx_req_session_text_disconnect_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_session_text_disconnect_t_session_handle_get(long j, vx_req_session_text_disconnect_t vx_req_session_text_disconnect_tVar);

    public static final native void vx_req_session_text_disconnect_t_session_handle_set(long j, vx_req_session_text_disconnect_t vx_req_session_text_disconnect_tVar, String str);

    public static final native String vx_req_session_text_disconnect_t_sessiongroup_handle_get(long j, vx_req_session_text_disconnect_t vx_req_session_text_disconnect_tVar);

    public static final native void vx_req_session_text_disconnect_t_sessiongroup_handle_set(long j, vx_req_session_text_disconnect_t vx_req_session_text_disconnect_tVar, String str);

    public static final native void vx_req_sessiongroup_add_session_create(long j);

    public static final native long vx_req_sessiongroup_add_session_t_base_get(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar);

    public static final native void vx_req_sessiongroup_add_session_t_base_set(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_sessiongroup_add_session_t_connect_audio_get(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar);

    public static final native void vx_req_sessiongroup_add_session_t_connect_audio_set(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar, int i);

    public static final native int vx_req_sessiongroup_add_session_t_connect_text_get(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar);

    public static final native void vx_req_sessiongroup_add_session_t_connect_text_set(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar, int i);

    public static final native int vx_req_sessiongroup_add_session_t_jitter_compensation_get(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar);

    public static final native void vx_req_sessiongroup_add_session_t_jitter_compensation_set(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar, int i);

    public static final native String vx_req_sessiongroup_add_session_t_name_get(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar);

    public static final native void vx_req_sessiongroup_add_session_t_name_set(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar, String str);

    public static final native String vx_req_sessiongroup_add_session_t_password_get(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar);

    public static final native int vx_req_sessiongroup_add_session_t_password_hash_algorithm_get(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar);

    public static final native void vx_req_sessiongroup_add_session_t_password_hash_algorithm_set(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar, int i);

    public static final native void vx_req_sessiongroup_add_session_t_password_set(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar, String str);

    public static final native int vx_req_sessiongroup_add_session_t_session_font_id_get(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar);

    public static final native void vx_req_sessiongroup_add_session_t_session_font_id_set(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar, int i);

    public static final native String vx_req_sessiongroup_add_session_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar);

    public static final native void vx_req_sessiongroup_add_session_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar, String str);

    public static final native String vx_req_sessiongroup_add_session_t_uri_get(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar);

    public static final native void vx_req_sessiongroup_add_session_t_uri_set(long j, vx_req_sessiongroup_add_session_t vx_req_sessiongroup_add_session_tVar, String str);

    public static final native void vx_req_sessiongroup_control_audio_injection_create(long j);

    public static final native int vx_req_sessiongroup_control_audio_injection_t_audio_injection_control_type_get(long j, vx_req_sessiongroup_control_audio_injection_t vx_req_sessiongroup_control_audio_injection_tVar);

    public static final native void vx_req_sessiongroup_control_audio_injection_t_audio_injection_control_type_set(long j, vx_req_sessiongroup_control_audio_injection_t vx_req_sessiongroup_control_audio_injection_tVar, int i);

    public static final native long vx_req_sessiongroup_control_audio_injection_t_base_get(long j, vx_req_sessiongroup_control_audio_injection_t vx_req_sessiongroup_control_audio_injection_tVar);

    public static final native void vx_req_sessiongroup_control_audio_injection_t_base_set(long j, vx_req_sessiongroup_control_audio_injection_t vx_req_sessiongroup_control_audio_injection_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_sessiongroup_control_audio_injection_t_filename_get(long j, vx_req_sessiongroup_control_audio_injection_t vx_req_sessiongroup_control_audio_injection_tVar);

    public static final native void vx_req_sessiongroup_control_audio_injection_t_filename_set(long j, vx_req_sessiongroup_control_audio_injection_t vx_req_sessiongroup_control_audio_injection_tVar, String str);

    public static final native String vx_req_sessiongroup_control_audio_injection_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_control_audio_injection_t vx_req_sessiongroup_control_audio_injection_tVar);

    public static final native void vx_req_sessiongroup_control_audio_injection_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_control_audio_injection_t vx_req_sessiongroup_control_audio_injection_tVar, String str);

    public static final native void vx_req_sessiongroup_control_playback_create(long j);

    public static final native long vx_req_sessiongroup_control_playback_t_base_get(long j, vx_req_sessiongroup_control_playback_t vx_req_sessiongroup_control_playback_tVar);

    public static final native void vx_req_sessiongroup_control_playback_t_base_set(long j, vx_req_sessiongroup_control_playback_t vx_req_sessiongroup_control_playback_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_sessiongroup_control_playback_t_filename_get(long j, vx_req_sessiongroup_control_playback_t vx_req_sessiongroup_control_playback_tVar);

    public static final native void vx_req_sessiongroup_control_playback_t_filename_set(long j, vx_req_sessiongroup_control_playback_t vx_req_sessiongroup_control_playback_tVar, String str);

    public static final native int vx_req_sessiongroup_control_playback_t_playback_control_type_get(long j, vx_req_sessiongroup_control_playback_t vx_req_sessiongroup_control_playback_tVar);

    public static final native void vx_req_sessiongroup_control_playback_t_playback_control_type_set(long j, vx_req_sessiongroup_control_playback_t vx_req_sessiongroup_control_playback_tVar, int i);

    public static final native String vx_req_sessiongroup_control_playback_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_control_playback_t vx_req_sessiongroup_control_playback_tVar);

    public static final native void vx_req_sessiongroup_control_playback_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_control_playback_t vx_req_sessiongroup_control_playback_tVar, String str);

    public static final native void vx_req_sessiongroup_control_recording_create(long j);

    public static final native long vx_req_sessiongroup_control_recording_t_base_get(long j, vx_req_sessiongroup_control_recording_t vx_req_sessiongroup_control_recording_tVar);

    public static final native void vx_req_sessiongroup_control_recording_t_base_set(long j, vx_req_sessiongroup_control_recording_t vx_req_sessiongroup_control_recording_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_sessiongroup_control_recording_t_delta_frames_per_control_frame_get(long j, vx_req_sessiongroup_control_recording_t vx_req_sessiongroup_control_recording_tVar);

    public static final native void vx_req_sessiongroup_control_recording_t_delta_frames_per_control_frame_set(long j, vx_req_sessiongroup_control_recording_t vx_req_sessiongroup_control_recording_tVar, int i);

    public static final native int vx_req_sessiongroup_control_recording_t_enable_audio_recording_events_get(long j, vx_req_sessiongroup_control_recording_t vx_req_sessiongroup_control_recording_tVar);

    public static final native void vx_req_sessiongroup_control_recording_t_enable_audio_recording_events_set(long j, vx_req_sessiongroup_control_recording_t vx_req_sessiongroup_control_recording_tVar, int i);

    public static final native String vx_req_sessiongroup_control_recording_t_filename_get(long j, vx_req_sessiongroup_control_recording_t vx_req_sessiongroup_control_recording_tVar);

    public static final native void vx_req_sessiongroup_control_recording_t_filename_set(long j, vx_req_sessiongroup_control_recording_t vx_req_sessiongroup_control_recording_tVar, String str);

    public static final native int vx_req_sessiongroup_control_recording_t_loop_mode_duration_seconds_get(long j, vx_req_sessiongroup_control_recording_t vx_req_sessiongroup_control_recording_tVar);

    public static final native void vx_req_sessiongroup_control_recording_t_loop_mode_duration_seconds_set(long j, vx_req_sessiongroup_control_recording_t vx_req_sessiongroup_control_recording_tVar, int i);

    public static final native int vx_req_sessiongroup_control_recording_t_recording_control_type_get(long j, vx_req_sessiongroup_control_recording_t vx_req_sessiongroup_control_recording_tVar);

    public static final native void vx_req_sessiongroup_control_recording_t_recording_control_type_set(long j, vx_req_sessiongroup_control_recording_t vx_req_sessiongroup_control_recording_tVar, int i);

    public static final native String vx_req_sessiongroup_control_recording_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_control_recording_t vx_req_sessiongroup_control_recording_tVar);

    public static final native void vx_req_sessiongroup_control_recording_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_control_recording_t vx_req_sessiongroup_control_recording_tVar, String str);

    public static final native void vx_req_sessiongroup_create_create(long j);

    public static final native String vx_req_sessiongroup_create_t_account_handle_get(long j, vx_req_sessiongroup_create_t vx_req_sessiongroup_create_tVar);

    public static final native void vx_req_sessiongroup_create_t_account_handle_set(long j, vx_req_sessiongroup_create_t vx_req_sessiongroup_create_tVar, String str);

    public static final native String vx_req_sessiongroup_create_t_alias_username_get(long j, vx_req_sessiongroup_create_t vx_req_sessiongroup_create_tVar);

    public static final native void vx_req_sessiongroup_create_t_alias_username_set(long j, vx_req_sessiongroup_create_t vx_req_sessiongroup_create_tVar, String str);

    public static final native long vx_req_sessiongroup_create_t_base_get(long j, vx_req_sessiongroup_create_t vx_req_sessiongroup_create_tVar);

    public static final native void vx_req_sessiongroup_create_t_base_set(long j, vx_req_sessiongroup_create_t vx_req_sessiongroup_create_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_sessiongroup_create_t_capture_device_id_get(long j, vx_req_sessiongroup_create_t vx_req_sessiongroup_create_tVar);

    public static final native void vx_req_sessiongroup_create_t_capture_device_id_set(long j, vx_req_sessiongroup_create_t vx_req_sessiongroup_create_tVar, String str);

    public static final native int vx_req_sessiongroup_create_t_loop_mode_duration_seconds_get(long j, vx_req_sessiongroup_create_t vx_req_sessiongroup_create_tVar);

    public static final native void vx_req_sessiongroup_create_t_loop_mode_duration_seconds_set(long j, vx_req_sessiongroup_create_t vx_req_sessiongroup_create_tVar, int i);

    public static final native String vx_req_sessiongroup_create_t_render_device_id_get(long j, vx_req_sessiongroup_create_t vx_req_sessiongroup_create_tVar);

    public static final native void vx_req_sessiongroup_create_t_render_device_id_set(long j, vx_req_sessiongroup_create_t vx_req_sessiongroup_create_tVar, String str);

    public static final native int vx_req_sessiongroup_create_t_type_get(long j, vx_req_sessiongroup_create_t vx_req_sessiongroup_create_tVar);

    public static final native void vx_req_sessiongroup_create_t_type_set(long j, vx_req_sessiongroup_create_t vx_req_sessiongroup_create_tVar, int i);

    public static final native void vx_req_sessiongroup_get_stats_create(long j);

    public static final native long vx_req_sessiongroup_get_stats_t_base_get(long j, vx_req_sessiongroup_get_stats_t vx_req_sessiongroup_get_stats_tVar);

    public static final native void vx_req_sessiongroup_get_stats_t_base_set(long j, vx_req_sessiongroup_get_stats_t vx_req_sessiongroup_get_stats_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_sessiongroup_get_stats_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_get_stats_t vx_req_sessiongroup_get_stats_tVar);

    public static final native void vx_req_sessiongroup_get_stats_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_get_stats_t vx_req_sessiongroup_get_stats_tVar, String str);

    public static final native void vx_req_sessiongroup_remove_session_create(long j);

    public static final native long vx_req_sessiongroup_remove_session_t_base_get(long j, vx_req_sessiongroup_remove_session_t vx_req_sessiongroup_remove_session_tVar);

    public static final native void vx_req_sessiongroup_remove_session_t_base_set(long j, vx_req_sessiongroup_remove_session_t vx_req_sessiongroup_remove_session_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_sessiongroup_remove_session_t_session_handle_get(long j, vx_req_sessiongroup_remove_session_t vx_req_sessiongroup_remove_session_tVar);

    public static final native void vx_req_sessiongroup_remove_session_t_session_handle_set(long j, vx_req_sessiongroup_remove_session_t vx_req_sessiongroup_remove_session_tVar, String str);

    public static final native String vx_req_sessiongroup_remove_session_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_remove_session_t vx_req_sessiongroup_remove_session_tVar);

    public static final native void vx_req_sessiongroup_remove_session_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_remove_session_t vx_req_sessiongroup_remove_session_tVar, String str);

    public static final native void vx_req_sessiongroup_reset_focus_create(long j);

    public static final native long vx_req_sessiongroup_reset_focus_t_base_get(long j, vx_req_sessiongroup_reset_focus_t vx_req_sessiongroup_reset_focus_tVar);

    public static final native void vx_req_sessiongroup_reset_focus_t_base_set(long j, vx_req_sessiongroup_reset_focus_t vx_req_sessiongroup_reset_focus_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_sessiongroup_reset_focus_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_reset_focus_t vx_req_sessiongroup_reset_focus_tVar);

    public static final native void vx_req_sessiongroup_reset_focus_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_reset_focus_t vx_req_sessiongroup_reset_focus_tVar, String str);

    public static final native void vx_req_sessiongroup_set_focus_create(long j);

    public static final native long vx_req_sessiongroup_set_focus_t_base_get(long j, vx_req_sessiongroup_set_focus_t vx_req_sessiongroup_set_focus_tVar);

    public static final native void vx_req_sessiongroup_set_focus_t_base_set(long j, vx_req_sessiongroup_set_focus_t vx_req_sessiongroup_set_focus_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_sessiongroup_set_focus_t_session_handle_get(long j, vx_req_sessiongroup_set_focus_t vx_req_sessiongroup_set_focus_tVar);

    public static final native void vx_req_sessiongroup_set_focus_t_session_handle_set(long j, vx_req_sessiongroup_set_focus_t vx_req_sessiongroup_set_focus_tVar, String str);

    public static final native String vx_req_sessiongroup_set_focus_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_set_focus_t vx_req_sessiongroup_set_focus_tVar);

    public static final native void vx_req_sessiongroup_set_focus_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_set_focus_t vx_req_sessiongroup_set_focus_tVar, String str);

    public static final native void vx_req_sessiongroup_set_playback_options_create(long j);

    public static final native long vx_req_sessiongroup_set_playback_options_t_base_get(long j, vx_req_sessiongroup_set_playback_options_t vx_req_sessiongroup_set_playback_options_tVar);

    public static final native void vx_req_sessiongroup_set_playback_options_t_base_set(long j, vx_req_sessiongroup_set_playback_options_t vx_req_sessiongroup_set_playback_options_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_req_sessiongroup_set_playback_options_t_frame_number_get(long j, vx_req_sessiongroup_set_playback_options_t vx_req_sessiongroup_set_playback_options_tVar);

    public static final native void vx_req_sessiongroup_set_playback_options_t_frame_number_set(long j, vx_req_sessiongroup_set_playback_options_t vx_req_sessiongroup_set_playback_options_tVar, int i);

    public static final native int vx_req_sessiongroup_set_playback_options_t_playback_mode_get(long j, vx_req_sessiongroup_set_playback_options_t vx_req_sessiongroup_set_playback_options_tVar);

    public static final native void vx_req_sessiongroup_set_playback_options_t_playback_mode_set(long j, vx_req_sessiongroup_set_playback_options_t vx_req_sessiongroup_set_playback_options_tVar, int i);

    public static final native double vx_req_sessiongroup_set_playback_options_t_playback_speed_get(long j, vx_req_sessiongroup_set_playback_options_t vx_req_sessiongroup_set_playback_options_tVar);

    public static final native void vx_req_sessiongroup_set_playback_options_t_playback_speed_set(long j, vx_req_sessiongroup_set_playback_options_t vx_req_sessiongroup_set_playback_options_tVar, double d);

    public static final native String vx_req_sessiongroup_set_playback_options_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_set_playback_options_t vx_req_sessiongroup_set_playback_options_tVar);

    public static final native void vx_req_sessiongroup_set_playback_options_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_set_playback_options_t vx_req_sessiongroup_set_playback_options_tVar, String str);

    public static final native void vx_req_sessiongroup_set_session_3d_position_create(long j);

    public static final native long vx_req_sessiongroup_set_session_3d_position_t_base_get(long j, vx_req_sessiongroup_set_session_3d_position_t vx_req_sessiongroup_set_session_3d_position_tVar);

    public static final native void vx_req_sessiongroup_set_session_3d_position_t_base_set(long j, vx_req_sessiongroup_set_session_3d_position_t vx_req_sessiongroup_set_session_3d_position_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native double vx_req_sessiongroup_set_session_3d_position_t_get_speaker_position_item(long j, vx_req_sessiongroup_set_session_3d_position_t vx_req_sessiongroup_set_session_3d_position_tVar, int i);

    public static final native String vx_req_sessiongroup_set_session_3d_position_t_session_handle_get(long j, vx_req_sessiongroup_set_session_3d_position_t vx_req_sessiongroup_set_session_3d_position_tVar);

    public static final native void vx_req_sessiongroup_set_session_3d_position_t_session_handle_set(long j, vx_req_sessiongroup_set_session_3d_position_t vx_req_sessiongroup_set_session_3d_position_tVar, String str);

    public static final native String vx_req_sessiongroup_set_session_3d_position_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_set_session_3d_position_t vx_req_sessiongroup_set_session_3d_position_tVar);

    public static final native void vx_req_sessiongroup_set_session_3d_position_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_set_session_3d_position_t vx_req_sessiongroup_set_session_3d_position_tVar, String str);

    public static final native void vx_req_sessiongroup_set_session_3d_position_t_set_speaker_position_item(long j, vx_req_sessiongroup_set_session_3d_position_t vx_req_sessiongroup_set_session_3d_position_tVar, int i, double d);

    public static final native long vx_req_sessiongroup_set_session_3d_position_t_speaker_at_orientation_get(long j, vx_req_sessiongroup_set_session_3d_position_t vx_req_sessiongroup_set_session_3d_position_tVar);

    public static final native void vx_req_sessiongroup_set_session_3d_position_t_speaker_at_orientation_set(long j, vx_req_sessiongroup_set_session_3d_position_t vx_req_sessiongroup_set_session_3d_position_tVar, long j2);

    public static final native long vx_req_sessiongroup_set_session_3d_position_t_speaker_position_get(long j, vx_req_sessiongroup_set_session_3d_position_t vx_req_sessiongroup_set_session_3d_position_tVar);

    public static final native void vx_req_sessiongroup_set_session_3d_position_t_speaker_position_set(long j, vx_req_sessiongroup_set_session_3d_position_t vx_req_sessiongroup_set_session_3d_position_tVar, long j2);

    public static final native void vx_req_sessiongroup_set_tx_all_sessions_create(long j);

    public static final native long vx_req_sessiongroup_set_tx_all_sessions_t_base_get(long j, vx_req_sessiongroup_set_tx_all_sessions_t vx_req_sessiongroup_set_tx_all_sessions_tVar);

    public static final native void vx_req_sessiongroup_set_tx_all_sessions_t_base_set(long j, vx_req_sessiongroup_set_tx_all_sessions_t vx_req_sessiongroup_set_tx_all_sessions_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_sessiongroup_set_tx_all_sessions_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_set_tx_all_sessions_t vx_req_sessiongroup_set_tx_all_sessions_tVar);

    public static final native void vx_req_sessiongroup_set_tx_all_sessions_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_set_tx_all_sessions_t vx_req_sessiongroup_set_tx_all_sessions_tVar, String str);

    public static final native void vx_req_sessiongroup_set_tx_no_session_create(long j);

    public static final native long vx_req_sessiongroup_set_tx_no_session_t_base_get(long j, vx_req_sessiongroup_set_tx_no_session_t vx_req_sessiongroup_set_tx_no_session_tVar);

    public static final native void vx_req_sessiongroup_set_tx_no_session_t_base_set(long j, vx_req_sessiongroup_set_tx_no_session_t vx_req_sessiongroup_set_tx_no_session_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_sessiongroup_set_tx_no_session_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_set_tx_no_session_t vx_req_sessiongroup_set_tx_no_session_tVar);

    public static final native void vx_req_sessiongroup_set_tx_no_session_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_set_tx_no_session_t vx_req_sessiongroup_set_tx_no_session_tVar, String str);

    public static final native void vx_req_sessiongroup_set_tx_session_create(long j);

    public static final native long vx_req_sessiongroup_set_tx_session_t_base_get(long j, vx_req_sessiongroup_set_tx_session_t vx_req_sessiongroup_set_tx_session_tVar);

    public static final native void vx_req_sessiongroup_set_tx_session_t_base_set(long j, vx_req_sessiongroup_set_tx_session_t vx_req_sessiongroup_set_tx_session_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_sessiongroup_set_tx_session_t_session_handle_get(long j, vx_req_sessiongroup_set_tx_session_t vx_req_sessiongroup_set_tx_session_tVar);

    public static final native void vx_req_sessiongroup_set_tx_session_t_session_handle_set(long j, vx_req_sessiongroup_set_tx_session_t vx_req_sessiongroup_set_tx_session_tVar, String str);

    public static final native String vx_req_sessiongroup_set_tx_session_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_set_tx_session_t vx_req_sessiongroup_set_tx_session_tVar);

    public static final native void vx_req_sessiongroup_set_tx_session_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_set_tx_session_t vx_req_sessiongroup_set_tx_session_tVar, String str);

    public static final native void vx_req_sessiongroup_terminate_create(long j);

    public static final native long vx_req_sessiongroup_terminate_t_base_get(long j, vx_req_sessiongroup_terminate_t vx_req_sessiongroup_terminate_tVar);

    public static final native void vx_req_sessiongroup_terminate_t_base_set(long j, vx_req_sessiongroup_terminate_t vx_req_sessiongroup_terminate_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_sessiongroup_terminate_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_terminate_t vx_req_sessiongroup_terminate_tVar);

    public static final native void vx_req_sessiongroup_terminate_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_terminate_t vx_req_sessiongroup_terminate_tVar, String str);

    public static final native void vx_req_sessiongroup_unset_focus_create(long j);

    public static final native long vx_req_sessiongroup_unset_focus_t_base_get(long j, vx_req_sessiongroup_unset_focus_t vx_req_sessiongroup_unset_focus_tVar);

    public static final native void vx_req_sessiongroup_unset_focus_t_base_set(long j, vx_req_sessiongroup_unset_focus_t vx_req_sessiongroup_unset_focus_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native String vx_req_sessiongroup_unset_focus_t_session_handle_get(long j, vx_req_sessiongroup_unset_focus_t vx_req_sessiongroup_unset_focus_tVar);

    public static final native void vx_req_sessiongroup_unset_focus_t_session_handle_set(long j, vx_req_sessiongroup_unset_focus_t vx_req_sessiongroup_unset_focus_tVar, String str);

    public static final native String vx_req_sessiongroup_unset_focus_t_sessiongroup_handle_get(long j, vx_req_sessiongroup_unset_focus_t vx_req_sessiongroup_unset_focus_tVar);

    public static final native void vx_req_sessiongroup_unset_focus_t_sessiongroup_handle_set(long j, vx_req_sessiongroup_unset_focus_t vx_req_sessiongroup_unset_focus_tVar, String str);

    public static final native void vx_request_to_xml(long j, long j2);

    public static final native String vx_resp_account_anonymous_login_t_account_handle_get(long j, vx_resp_account_anonymous_login_t vx_resp_account_anonymous_login_tVar);

    public static final native void vx_resp_account_anonymous_login_t_account_handle_set(long j, vx_resp_account_anonymous_login_t vx_resp_account_anonymous_login_tVar, String str);

    public static final native int vx_resp_account_anonymous_login_t_account_id_get(long j, vx_resp_account_anonymous_login_t vx_resp_account_anonymous_login_tVar);

    public static final native void vx_resp_account_anonymous_login_t_account_id_set(long j, vx_resp_account_anonymous_login_t vx_resp_account_anonymous_login_tVar, int i);

    public static final native long vx_resp_account_anonymous_login_t_base_get(long j, vx_resp_account_anonymous_login_t vx_resp_account_anonymous_login_tVar);

    public static final native void vx_resp_account_anonymous_login_t_base_set(long j, vx_resp_account_anonymous_login_t vx_resp_account_anonymous_login_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native String vx_resp_account_anonymous_login_t_displayname_get(long j, vx_resp_account_anonymous_login_t vx_resp_account_anonymous_login_tVar);

    public static final native void vx_resp_account_anonymous_login_t_displayname_set(long j, vx_resp_account_anonymous_login_t vx_resp_account_anonymous_login_tVar, String str);

    public static final native String vx_resp_account_anonymous_login_t_uri_get(long j, vx_resp_account_anonymous_login_t vx_resp_account_anonymous_login_tVar);

    public static final native void vx_resp_account_anonymous_login_t_uri_set(long j, vx_resp_account_anonymous_login_t vx_resp_account_anonymous_login_tVar, String str);

    public static final native String vx_resp_account_authtoken_login_t_account_handle_get(long j, vx_resp_account_authtoken_login_t vx_resp_account_authtoken_login_tVar);

    public static final native void vx_resp_account_authtoken_login_t_account_handle_set(long j, vx_resp_account_authtoken_login_t vx_resp_account_authtoken_login_tVar, String str);

    public static final native int vx_resp_account_authtoken_login_t_account_id_get(long j, vx_resp_account_authtoken_login_t vx_resp_account_authtoken_login_tVar);

    public static final native void vx_resp_account_authtoken_login_t_account_id_set(long j, vx_resp_account_authtoken_login_t vx_resp_account_authtoken_login_tVar, int i);

    public static final native long vx_resp_account_authtoken_login_t_base_get(long j, vx_resp_account_authtoken_login_t vx_resp_account_authtoken_login_tVar);

    public static final native void vx_resp_account_authtoken_login_t_base_set(long j, vx_resp_account_authtoken_login_t vx_resp_account_authtoken_login_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native String vx_resp_account_authtoken_login_t_display_name_get(long j, vx_resp_account_authtoken_login_t vx_resp_account_authtoken_login_tVar);

    public static final native void vx_resp_account_authtoken_login_t_display_name_set(long j, vx_resp_account_authtoken_login_t vx_resp_account_authtoken_login_tVar, String str);

    public static final native int vx_resp_account_authtoken_login_t_num_aliases_get(long j, vx_resp_account_authtoken_login_t vx_resp_account_authtoken_login_tVar);

    public static final native void vx_resp_account_authtoken_login_t_num_aliases_set(long j, vx_resp_account_authtoken_login_t vx_resp_account_authtoken_login_tVar, int i);

    public static final native String vx_resp_account_authtoken_login_t_uri_get(long j, vx_resp_account_authtoken_login_t vx_resp_account_authtoken_login_tVar);

    public static final native void vx_resp_account_authtoken_login_t_uri_set(long j, vx_resp_account_authtoken_login_t vx_resp_account_authtoken_login_tVar, String str);

    public static final native String vx_resp_account_authtoken_login_t_user_name_get(long j, vx_resp_account_authtoken_login_t vx_resp_account_authtoken_login_tVar);

    public static final native void vx_resp_account_authtoken_login_t_user_name_set(long j, vx_resp_account_authtoken_login_t vx_resp_account_authtoken_login_tVar, String str);

    public static final native long vx_resp_account_buddy_delete_t_base_get(long j, vx_resp_account_buddy_delete_t vx_resp_account_buddy_delete_tVar);

    public static final native void vx_resp_account_buddy_delete_t_base_set(long j, vx_resp_account_buddy_delete_t vx_resp_account_buddy_delete_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_buddy_search_t_base_get(long j, vx_resp_account_buddy_search_t vx_resp_account_buddy_search_tVar);

    public static final native void vx_resp_account_buddy_search_t_base_set(long j, vx_resp_account_buddy_search_t vx_resp_account_buddy_search_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_buddy_search_t_buddies_get(long j, vx_resp_account_buddy_search_t vx_resp_account_buddy_search_tVar);

    public static final native void vx_resp_account_buddy_search_t_buddies_set(long j, vx_resp_account_buddy_search_t vx_resp_account_buddy_search_tVar, long j2);

    public static final native int vx_resp_account_buddy_search_t_buddy_count_get(long j, vx_resp_account_buddy_search_t vx_resp_account_buddy_search_tVar);

    public static final native void vx_resp_account_buddy_search_t_buddy_count_set(long j, vx_resp_account_buddy_search_t vx_resp_account_buddy_search_tVar, int i);

    public static final native int vx_resp_account_buddy_search_t_from_get(long j, vx_resp_account_buddy_search_t vx_resp_account_buddy_search_tVar);

    public static final native void vx_resp_account_buddy_search_t_from_set(long j, vx_resp_account_buddy_search_t vx_resp_account_buddy_search_tVar, int i);

    public static final native long vx_resp_account_buddy_search_t_get_buddies_item(long j, vx_resp_account_buddy_search_t vx_resp_account_buddy_search_tVar, int i);

    public static final native int vx_resp_account_buddy_search_t_page_get(long j, vx_resp_account_buddy_search_t vx_resp_account_buddy_search_tVar);

    public static final native void vx_resp_account_buddy_search_t_page_set(long j, vx_resp_account_buddy_search_t vx_resp_account_buddy_search_tVar, int i);

    public static final native int vx_resp_account_buddy_search_t_to_get(long j, vx_resp_account_buddy_search_t vx_resp_account_buddy_search_tVar);

    public static final native void vx_resp_account_buddy_search_t_to_set(long j, vx_resp_account_buddy_search_t vx_resp_account_buddy_search_tVar, int i);

    public static final native int vx_resp_account_buddy_set_t_account_id_get(long j, vx_resp_account_buddy_set_t vx_resp_account_buddy_set_tVar);

    public static final native void vx_resp_account_buddy_set_t_account_id_set(long j, vx_resp_account_buddy_set_t vx_resp_account_buddy_set_tVar, int i);

    public static final native long vx_resp_account_buddy_set_t_base_get(long j, vx_resp_account_buddy_set_t vx_resp_account_buddy_set_tVar);

    public static final native void vx_resp_account_buddy_set_t_base_set(long j, vx_resp_account_buddy_set_t vx_resp_account_buddy_set_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_buddygroup_delete_t_base_get(long j, vx_resp_account_buddygroup_delete_t vx_resp_account_buddygroup_delete_tVar);

    public static final native void vx_resp_account_buddygroup_delete_t_base_set(long j, vx_resp_account_buddygroup_delete_t vx_resp_account_buddygroup_delete_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_buddygroup_set_t_base_get(long j, vx_resp_account_buddygroup_set_t vx_resp_account_buddygroup_set_tVar);

    public static final native void vx_resp_account_buddygroup_set_t_base_set(long j, vx_resp_account_buddygroup_set_t vx_resp_account_buddygroup_set_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native int vx_resp_account_buddygroup_set_t_group_id_get(long j, vx_resp_account_buddygroup_set_t vx_resp_account_buddygroup_set_tVar);

    public static final native void vx_resp_account_buddygroup_set_t_group_id_set(long j, vx_resp_account_buddygroup_set_t vx_resp_account_buddygroup_set_tVar, int i);

    public static final native long vx_resp_account_channel_add_acl_t_base_get(long j, vx_resp_account_channel_add_acl_t vx_resp_account_channel_add_acl_tVar);

    public static final native void vx_resp_account_channel_add_acl_t_base_set(long j, vx_resp_account_channel_add_acl_t vx_resp_account_channel_add_acl_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_channel_add_moderator_t_base_get(long j, vx_resp_account_channel_add_moderator_t vx_resp_account_channel_add_moderator_tVar);

    public static final native void vx_resp_account_channel_add_moderator_t_base_set(long j, vx_resp_account_channel_add_moderator_t vx_resp_account_channel_add_moderator_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_channel_change_owner_t_base_get(long j, vx_resp_account_channel_change_owner_t vx_resp_account_channel_change_owner_tVar);

    public static final native void vx_resp_account_channel_change_owner_t_base_set(long j, vx_resp_account_channel_change_owner_t vx_resp_account_channel_change_owner_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_channel_create_t_base_get(long j, vx_resp_account_channel_create_t vx_resp_account_channel_create_tVar);

    public static final native void vx_resp_account_channel_create_t_base_set(long j, vx_resp_account_channel_create_t vx_resp_account_channel_create_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native String vx_resp_account_channel_create_t_channel_uri_get(long j, vx_resp_account_channel_create_t vx_resp_account_channel_create_tVar);

    public static final native void vx_resp_account_channel_create_t_channel_uri_set(long j, vx_resp_account_channel_create_t vx_resp_account_channel_create_tVar, String str);

    public static final native long vx_resp_account_channel_delete_t_base_get(long j, vx_resp_account_channel_delete_t vx_resp_account_channel_delete_tVar);

    public static final native void vx_resp_account_channel_delete_t_base_set(long j, vx_resp_account_channel_delete_t vx_resp_account_channel_delete_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_channel_favorite_delete_t_base_get(long j, vx_resp_account_channel_favorite_delete_t vx_resp_account_channel_favorite_delete_tVar);

    public static final native void vx_resp_account_channel_favorite_delete_t_base_set(long j, vx_resp_account_channel_favorite_delete_t vx_resp_account_channel_favorite_delete_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_channel_favorite_group_delete_t_base_get(long j, vx_resp_account_channel_favorite_group_delete_t vx_resp_account_channel_favorite_group_delete_tVar);

    public static final native void vx_resp_account_channel_favorite_group_delete_t_base_set(long j, vx_resp_account_channel_favorite_group_delete_t vx_resp_account_channel_favorite_group_delete_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_channel_favorite_group_set_t_base_get(long j, vx_resp_account_channel_favorite_group_set_t vx_resp_account_channel_favorite_group_set_tVar);

    public static final native void vx_resp_account_channel_favorite_group_set_t_base_set(long j, vx_resp_account_channel_favorite_group_set_t vx_resp_account_channel_favorite_group_set_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native int vx_resp_account_channel_favorite_group_set_t_group_id_get(long j, vx_resp_account_channel_favorite_group_set_t vx_resp_account_channel_favorite_group_set_tVar);

    public static final native void vx_resp_account_channel_favorite_group_set_t_group_id_set(long j, vx_resp_account_channel_favorite_group_set_t vx_resp_account_channel_favorite_group_set_tVar, int i);

    public static final native long vx_resp_account_channel_favorite_set_t_base_get(long j, vx_resp_account_channel_favorite_set_t vx_resp_account_channel_favorite_set_tVar);

    public static final native void vx_resp_account_channel_favorite_set_t_base_set(long j, vx_resp_account_channel_favorite_set_t vx_resp_account_channel_favorite_set_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native int vx_resp_account_channel_favorite_set_t_channel_favorite_id_get(long j, vx_resp_account_channel_favorite_set_t vx_resp_account_channel_favorite_set_tVar);

    public static final native void vx_resp_account_channel_favorite_set_t_channel_favorite_id_set(long j, vx_resp_account_channel_favorite_set_t vx_resp_account_channel_favorite_set_tVar, int i);

    public static final native long vx_resp_account_channel_favorites_get_list_t_base_get(long j, vx_resp_account_channel_favorites_get_list_t vx_resp_account_channel_favorites_get_list_tVar);

    public static final native void vx_resp_account_channel_favorites_get_list_t_base_set(long j, vx_resp_account_channel_favorites_get_list_t vx_resp_account_channel_favorites_get_list_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native int vx_resp_account_channel_favorites_get_list_t_favorite_count_get(long j, vx_resp_account_channel_favorites_get_list_t vx_resp_account_channel_favorites_get_list_tVar);

    public static final native void vx_resp_account_channel_favorites_get_list_t_favorite_count_set(long j, vx_resp_account_channel_favorites_get_list_t vx_resp_account_channel_favorites_get_list_tVar, int i);

    public static final native long vx_resp_account_channel_favorites_get_list_t_favorites_get(long j, vx_resp_account_channel_favorites_get_list_t vx_resp_account_channel_favorites_get_list_tVar);

    public static final native void vx_resp_account_channel_favorites_get_list_t_favorites_set(long j, vx_resp_account_channel_favorites_get_list_t vx_resp_account_channel_favorites_get_list_tVar, long j2);

    public static final native long vx_resp_account_channel_favorites_get_list_t_get_favorites_item(long j, vx_resp_account_channel_favorites_get_list_t vx_resp_account_channel_favorites_get_list_tVar, int i);

    public static final native long vx_resp_account_channel_favorites_get_list_t_get_groups_item(long j, vx_resp_account_channel_favorites_get_list_t vx_resp_account_channel_favorites_get_list_tVar, int i);

    public static final native int vx_resp_account_channel_favorites_get_list_t_group_count_get(long j, vx_resp_account_channel_favorites_get_list_t vx_resp_account_channel_favorites_get_list_tVar);

    public static final native void vx_resp_account_channel_favorites_get_list_t_group_count_set(long j, vx_resp_account_channel_favorites_get_list_t vx_resp_account_channel_favorites_get_list_tVar, int i);

    public static final native long vx_resp_account_channel_favorites_get_list_t_groups_get(long j, vx_resp_account_channel_favorites_get_list_t vx_resp_account_channel_favorites_get_list_tVar);

    public static final native void vx_resp_account_channel_favorites_get_list_t_groups_set(long j, vx_resp_account_channel_favorites_get_list_t vx_resp_account_channel_favorites_get_list_tVar, long j2);

    public static final native long vx_resp_account_channel_get_acl_t_base_get(long j, vx_resp_account_channel_get_acl_t vx_resp_account_channel_get_acl_tVar);

    public static final native void vx_resp_account_channel_get_acl_t_base_set(long j, vx_resp_account_channel_get_acl_t vx_resp_account_channel_get_acl_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_channel_get_acl_t_get_participants_item(long j, vx_resp_account_channel_get_acl_t vx_resp_account_channel_get_acl_tVar, int i);

    public static final native long vx_resp_account_channel_get_acl_t_participants_get(long j, vx_resp_account_channel_get_acl_t vx_resp_account_channel_get_acl_tVar);

    public static final native void vx_resp_account_channel_get_acl_t_participants_set(long j, vx_resp_account_channel_get_acl_t vx_resp_account_channel_get_acl_tVar, long j2);

    public static final native int vx_resp_account_channel_get_acl_t_participants_size_get(long j, vx_resp_account_channel_get_acl_t vx_resp_account_channel_get_acl_tVar);

    public static final native void vx_resp_account_channel_get_acl_t_participants_size_set(long j, vx_resp_account_channel_get_acl_t vx_resp_account_channel_get_acl_tVar, int i);

    public static final native long vx_resp_account_channel_get_info_t_base_get(long j, vx_resp_account_channel_get_info_t vx_resp_account_channel_get_info_tVar);

    public static final native void vx_resp_account_channel_get_info_t_base_set(long j, vx_resp_account_channel_get_info_t vx_resp_account_channel_get_info_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_channel_get_info_t_channel_get(long j, vx_resp_account_channel_get_info_t vx_resp_account_channel_get_info_tVar);

    public static final native void vx_resp_account_channel_get_info_t_channel_set(long j, vx_resp_account_channel_get_info_t vx_resp_account_channel_get_info_tVar, long j2, vx_channel_t vx_channel_tVar);

    public static final native long vx_resp_account_channel_get_moderators_t_base_get(long j, vx_resp_account_channel_get_moderators_t vx_resp_account_channel_get_moderators_tVar);

    public static final native void vx_resp_account_channel_get_moderators_t_base_set(long j, vx_resp_account_channel_get_moderators_t vx_resp_account_channel_get_moderators_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_channel_get_moderators_t_get_participants_item(long j, vx_resp_account_channel_get_moderators_t vx_resp_account_channel_get_moderators_tVar, int i);

    public static final native long vx_resp_account_channel_get_moderators_t_participants_get(long j, vx_resp_account_channel_get_moderators_t vx_resp_account_channel_get_moderators_tVar);

    public static final native void vx_resp_account_channel_get_moderators_t_participants_set(long j, vx_resp_account_channel_get_moderators_t vx_resp_account_channel_get_moderators_tVar, long j2);

    public static final native int vx_resp_account_channel_get_moderators_t_participants_size_get(long j, vx_resp_account_channel_get_moderators_t vx_resp_account_channel_get_moderators_tVar);

    public static final native void vx_resp_account_channel_get_moderators_t_participants_size_set(long j, vx_resp_account_channel_get_moderators_t vx_resp_account_channel_get_moderators_tVar, int i);

    public static final native long vx_resp_account_channel_get_participants_t_base_get(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar);

    public static final native void vx_resp_account_channel_get_participants_t_base_set(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native int vx_resp_account_channel_get_participants_t_from_get(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar);

    public static final native void vx_resp_account_channel_get_participants_t_from_set(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar, int i);

    public static final native long vx_resp_account_channel_get_participants_t_get_participants_item(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar, int i);

    public static final native int vx_resp_account_channel_get_participants_t_page_get(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar);

    public static final native void vx_resp_account_channel_get_participants_t_page_set(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar, int i);

    public static final native int vx_resp_account_channel_get_participants_t_participant_count_get(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar);

    public static final native void vx_resp_account_channel_get_participants_t_participant_count_set(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar, int i);

    public static final native long vx_resp_account_channel_get_participants_t_participants_get(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar);

    public static final native void vx_resp_account_channel_get_participants_t_participants_set(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar, long j2);

    public static final native int vx_resp_account_channel_get_participants_t_to_get(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar);

    public static final native void vx_resp_account_channel_get_participants_t_to_set(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar, int i);

    public static final native int vx_resp_account_channel_get_participants_t_total_get(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar);

    public static final native void vx_resp_account_channel_get_participants_t_total_set(long j, vx_resp_account_channel_get_participants_t vx_resp_account_channel_get_participants_tVar, int i);

    public static final native long vx_resp_account_channel_remove_acl_t_base_get(long j, vx_resp_account_channel_remove_acl_t vx_resp_account_channel_remove_acl_tVar);

    public static final native void vx_resp_account_channel_remove_acl_t_base_set(long j, vx_resp_account_channel_remove_acl_t vx_resp_account_channel_remove_acl_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_channel_remove_moderator_t_base_get(long j, vx_resp_account_channel_remove_moderator_t vx_resp_account_channel_remove_moderator_tVar);

    public static final native void vx_resp_account_channel_remove_moderator_t_base_set(long j, vx_resp_account_channel_remove_moderator_t vx_resp_account_channel_remove_moderator_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_channel_search_t_base_get(long j, vx_resp_account_channel_search_t vx_resp_account_channel_search_tVar);

    public static final native void vx_resp_account_channel_search_t_base_set(long j, vx_resp_account_channel_search_t vx_resp_account_channel_search_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native int vx_resp_account_channel_search_t_channel_count_get(long j, vx_resp_account_channel_search_t vx_resp_account_channel_search_tVar);

    public static final native void vx_resp_account_channel_search_t_channel_count_set(long j, vx_resp_account_channel_search_t vx_resp_account_channel_search_tVar, int i);

    public static final native long vx_resp_account_channel_search_t_channels_get(long j, vx_resp_account_channel_search_t vx_resp_account_channel_search_tVar);

    public static final native void vx_resp_account_channel_search_t_channels_set(long j, vx_resp_account_channel_search_t vx_resp_account_channel_search_tVar, long j2);

    public static final native int vx_resp_account_channel_search_t_from_get(long j, vx_resp_account_channel_search_t vx_resp_account_channel_search_tVar);

    public static final native void vx_resp_account_channel_search_t_from_set(long j, vx_resp_account_channel_search_t vx_resp_account_channel_search_tVar, int i);

    public static final native long vx_resp_account_channel_search_t_get_channels_item(long j, vx_resp_account_channel_search_t vx_resp_account_channel_search_tVar, int i);

    public static final native int vx_resp_account_channel_search_t_page_get(long j, vx_resp_account_channel_search_t vx_resp_account_channel_search_tVar);

    public static final native void vx_resp_account_channel_search_t_page_set(long j, vx_resp_account_channel_search_t vx_resp_account_channel_search_tVar, int i);

    public static final native int vx_resp_account_channel_search_t_to_get(long j, vx_resp_account_channel_search_t vx_resp_account_channel_search_tVar);

    public static final native void vx_resp_account_channel_search_t_to_set(long j, vx_resp_account_channel_search_t vx_resp_account_channel_search_tVar, int i);

    public static final native long vx_resp_account_channel_update_t_base_get(long j, vx_resp_account_channel_update_t vx_resp_account_channel_update_tVar);

    public static final native void vx_resp_account_channel_update_t_base_set(long j, vx_resp_account_channel_update_t vx_resp_account_channel_update_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_create_auto_accept_rule_t_base_get(long j, vx_resp_account_create_auto_accept_rule_t vx_resp_account_create_auto_accept_rule_tVar);

    public static final native void vx_resp_account_create_auto_accept_rule_t_base_set(long j, vx_resp_account_create_auto_accept_rule_t vx_resp_account_create_auto_accept_rule_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_create_block_rule_t_base_get(long j, vx_resp_account_create_block_rule_t vx_resp_account_create_block_rule_tVar);

    public static final native void vx_resp_account_create_block_rule_t_base_set(long j, vx_resp_account_create_block_rule_t vx_resp_account_create_block_rule_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_delete_auto_accept_rule_t_base_get(long j, vx_resp_account_delete_auto_accept_rule_t vx_resp_account_delete_auto_accept_rule_tVar);

    public static final native void vx_resp_account_delete_auto_accept_rule_t_base_set(long j, vx_resp_account_delete_auto_accept_rule_t vx_resp_account_delete_auto_accept_rule_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_delete_block_rule_t_base_get(long j, vx_resp_account_delete_block_rule_t vx_resp_account_delete_block_rule_tVar);

    public static final native void vx_resp_account_delete_block_rule_t_base_set(long j, vx_resp_account_delete_block_rule_t vx_resp_account_delete_block_rule_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_get_account_t_account_get(long j, vx_resp_account_get_account_t vx_resp_account_get_account_tVar);

    public static final native void vx_resp_account_get_account_t_account_set(long j, vx_resp_account_get_account_t vx_resp_account_get_account_tVar, long j2, vx_account_t vx_account_tVar);

    public static final native long vx_resp_account_get_account_t_base_get(long j, vx_resp_account_get_account_t vx_resp_account_get_account_tVar);

    public static final native void vx_resp_account_get_account_t_base_set(long j, vx_resp_account_get_account_t vx_resp_account_get_account_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_get_session_fonts_t_base_get(long j, vx_resp_account_get_session_fonts_t vx_resp_account_get_session_fonts_tVar);

    public static final native void vx_resp_account_get_session_fonts_t_base_set(long j, vx_resp_account_get_session_fonts_t vx_resp_account_get_session_fonts_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_get_session_fonts_t_get_session_fonts_item(long j, vx_resp_account_get_session_fonts_t vx_resp_account_get_session_fonts_tVar, int i);

    public static final native int vx_resp_account_get_session_fonts_t_session_font_count_get(long j, vx_resp_account_get_session_fonts_t vx_resp_account_get_session_fonts_tVar);

    public static final native void vx_resp_account_get_session_fonts_t_session_font_count_set(long j, vx_resp_account_get_session_fonts_t vx_resp_account_get_session_fonts_tVar, int i);

    public static final native long vx_resp_account_get_session_fonts_t_session_fonts_get(long j, vx_resp_account_get_session_fonts_t vx_resp_account_get_session_fonts_tVar);

    public static final native void vx_resp_account_get_session_fonts_t_session_fonts_set(long j, vx_resp_account_get_session_fonts_t vx_resp_account_get_session_fonts_tVar, long j2);

    public static final native long vx_resp_account_get_template_fonts_t_base_get(long j, vx_resp_account_get_template_fonts_t vx_resp_account_get_template_fonts_tVar);

    public static final native void vx_resp_account_get_template_fonts_t_base_set(long j, vx_resp_account_get_template_fonts_t vx_resp_account_get_template_fonts_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_get_template_fonts_t_get_template_fonts_item(long j, vx_resp_account_get_template_fonts_t vx_resp_account_get_template_fonts_tVar, int i);

    public static final native int vx_resp_account_get_template_fonts_t_template_font_count_get(long j, vx_resp_account_get_template_fonts_t vx_resp_account_get_template_fonts_tVar);

    public static final native void vx_resp_account_get_template_fonts_t_template_font_count_set(long j, vx_resp_account_get_template_fonts_t vx_resp_account_get_template_fonts_tVar, int i);

    public static final native long vx_resp_account_get_template_fonts_t_template_fonts_get(long j, vx_resp_account_get_template_fonts_t vx_resp_account_get_template_fonts_tVar);

    public static final native void vx_resp_account_get_template_fonts_t_template_fonts_set(long j, vx_resp_account_get_template_fonts_t vx_resp_account_get_template_fonts_tVar, long j2);

    public static final native long vx_resp_account_list_auto_accept_rules_t_auto_accept_rules_get(long j, vx_resp_account_list_auto_accept_rules_t vx_resp_account_list_auto_accept_rules_tVar);

    public static final native void vx_resp_account_list_auto_accept_rules_t_auto_accept_rules_set(long j, vx_resp_account_list_auto_accept_rules_t vx_resp_account_list_auto_accept_rules_tVar, long j2);

    public static final native long vx_resp_account_list_auto_accept_rules_t_base_get(long j, vx_resp_account_list_auto_accept_rules_t vx_resp_account_list_auto_accept_rules_tVar);

    public static final native void vx_resp_account_list_auto_accept_rules_t_base_set(long j, vx_resp_account_list_auto_accept_rules_t vx_resp_account_list_auto_accept_rules_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_list_auto_accept_rules_t_get_auto_accept_rules_item(long j, vx_resp_account_list_auto_accept_rules_t vx_resp_account_list_auto_accept_rules_tVar, int i);

    public static final native int vx_resp_account_list_auto_accept_rules_t_rule_count_get(long j, vx_resp_account_list_auto_accept_rules_t vx_resp_account_list_auto_accept_rules_tVar);

    public static final native void vx_resp_account_list_auto_accept_rules_t_rule_count_set(long j, vx_resp_account_list_auto_accept_rules_t vx_resp_account_list_auto_accept_rules_tVar, int i);

    public static final native long vx_resp_account_list_block_rules_t_base_get(long j, vx_resp_account_list_block_rules_t vx_resp_account_list_block_rules_tVar);

    public static final native void vx_resp_account_list_block_rules_t_base_set(long j, vx_resp_account_list_block_rules_t vx_resp_account_list_block_rules_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_list_block_rules_t_block_rules_get(long j, vx_resp_account_list_block_rules_t vx_resp_account_list_block_rules_tVar);

    public static final native void vx_resp_account_list_block_rules_t_block_rules_set(long j, vx_resp_account_list_block_rules_t vx_resp_account_list_block_rules_tVar, long j2);

    public static final native long vx_resp_account_list_block_rules_t_get_block_rules_item(long j, vx_resp_account_list_block_rules_t vx_resp_account_list_block_rules_tVar, int i);

    public static final native int vx_resp_account_list_block_rules_t_rule_count_get(long j, vx_resp_account_list_block_rules_t vx_resp_account_list_block_rules_tVar);

    public static final native void vx_resp_account_list_block_rules_t_rule_count_set(long j, vx_resp_account_list_block_rules_t vx_resp_account_list_block_rules_tVar, int i);

    public static final native long vx_resp_account_list_buddies_and_groups_t_base_get(long j, vx_resp_account_list_buddies_and_groups_t vx_resp_account_list_buddies_and_groups_tVar);

    public static final native void vx_resp_account_list_buddies_and_groups_t_base_set(long j, vx_resp_account_list_buddies_and_groups_t vx_resp_account_list_buddies_and_groups_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_list_buddies_and_groups_t_buddies_get(long j, vx_resp_account_list_buddies_and_groups_t vx_resp_account_list_buddies_and_groups_tVar);

    public static final native void vx_resp_account_list_buddies_and_groups_t_buddies_set(long j, vx_resp_account_list_buddies_and_groups_t vx_resp_account_list_buddies_and_groups_tVar, long j2);

    public static final native int vx_resp_account_list_buddies_and_groups_t_buddy_count_get(long j, vx_resp_account_list_buddies_and_groups_t vx_resp_account_list_buddies_and_groups_tVar);

    public static final native void vx_resp_account_list_buddies_and_groups_t_buddy_count_set(long j, vx_resp_account_list_buddies_and_groups_t vx_resp_account_list_buddies_and_groups_tVar, int i);

    public static final native long vx_resp_account_list_buddies_and_groups_t_get_buddies_item(long j, vx_resp_account_list_buddies_and_groups_t vx_resp_account_list_buddies_and_groups_tVar, int i);

    public static final native long vx_resp_account_list_buddies_and_groups_t_get_groups_item(long j, vx_resp_account_list_buddies_and_groups_t vx_resp_account_list_buddies_and_groups_tVar, int i);

    public static final native int vx_resp_account_list_buddies_and_groups_t_group_count_get(long j, vx_resp_account_list_buddies_and_groups_t vx_resp_account_list_buddies_and_groups_tVar);

    public static final native void vx_resp_account_list_buddies_and_groups_t_group_count_set(long j, vx_resp_account_list_buddies_and_groups_t vx_resp_account_list_buddies_and_groups_tVar, int i);

    public static final native long vx_resp_account_list_buddies_and_groups_t_groups_get(long j, vx_resp_account_list_buddies_and_groups_t vx_resp_account_list_buddies_and_groups_tVar);

    public static final native void vx_resp_account_list_buddies_and_groups_t_groups_set(long j, vx_resp_account_list_buddies_and_groups_t vx_resp_account_list_buddies_and_groups_tVar, long j2);

    public static final native String vx_resp_account_login_t_account_handle_get(long j, vx_resp_account_login_t vx_resp_account_login_tVar);

    public static final native void vx_resp_account_login_t_account_handle_set(long j, vx_resp_account_login_t vx_resp_account_login_tVar, String str);

    public static final native int vx_resp_account_login_t_account_id_get(long j, vx_resp_account_login_t vx_resp_account_login_tVar);

    public static final native void vx_resp_account_login_t_account_id_set(long j, vx_resp_account_login_t vx_resp_account_login_tVar, int i);

    public static final native long vx_resp_account_login_t_base_get(long j, vx_resp_account_login_t vx_resp_account_login_tVar);

    public static final native void vx_resp_account_login_t_base_set(long j, vx_resp_account_login_t vx_resp_account_login_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native String vx_resp_account_login_t_display_name_get(long j, vx_resp_account_login_t vx_resp_account_login_tVar);

    public static final native void vx_resp_account_login_t_display_name_set(long j, vx_resp_account_login_t vx_resp_account_login_tVar, String str);

    public static final native int vx_resp_account_login_t_num_aliases_get(long j, vx_resp_account_login_t vx_resp_account_login_tVar);

    public static final native void vx_resp_account_login_t_num_aliases_set(long j, vx_resp_account_login_t vx_resp_account_login_tVar, int i);

    public static final native String vx_resp_account_login_t_uri_get(long j, vx_resp_account_login_t vx_resp_account_login_tVar);

    public static final native void vx_resp_account_login_t_uri_set(long j, vx_resp_account_login_t vx_resp_account_login_tVar, String str);

    public static final native long vx_resp_account_logout_t_base_get(long j, vx_resp_account_logout_t vx_resp_account_logout_tVar);

    public static final native void vx_resp_account_logout_t_base_set(long j, vx_resp_account_logout_t vx_resp_account_logout_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_post_crash_dump_t_base_get(long j, vx_resp_account_post_crash_dump_t vx_resp_account_post_crash_dump_tVar);

    public static final native void vx_resp_account_post_crash_dump_t_base_set(long j, vx_resp_account_post_crash_dump_t vx_resp_account_post_crash_dump_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_send_message_t_base_get(long j, vx_resp_account_send_message_t vx_resp_account_send_message_tVar);

    public static final native void vx_resp_account_send_message_t_base_set(long j, vx_resp_account_send_message_t vx_resp_account_send_message_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_send_sms_t_base_get(long j, vx_resp_account_send_sms_t vx_resp_account_send_sms_tVar);

    public static final native void vx_resp_account_send_sms_t_base_set(long j, vx_resp_account_send_sms_t vx_resp_account_send_sms_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_send_subscription_reply_t_base_get(long j, vx_resp_account_send_subscription_reply_t vx_resp_account_send_subscription_reply_tVar);

    public static final native void vx_resp_account_send_subscription_reply_t_base_set(long j, vx_resp_account_send_subscription_reply_t vx_resp_account_send_subscription_reply_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_send_user_app_data_t_base_get(long j, vx_resp_account_send_user_app_data_t vx_resp_account_send_user_app_data_tVar);

    public static final native void vx_resp_account_send_user_app_data_t_base_set(long j, vx_resp_account_send_user_app_data_t vx_resp_account_send_user_app_data_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_set_login_properties_t_base_get(long j, vx_resp_account_set_login_properties_t vx_resp_account_set_login_properties_tVar);

    public static final native void vx_resp_account_set_login_properties_t_base_set(long j, vx_resp_account_set_login_properties_t vx_resp_account_set_login_properties_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_set_presence_t_base_get(long j, vx_resp_account_set_presence_t vx_resp_account_set_presence_tVar);

    public static final native void vx_resp_account_set_presence_t_base_set(long j, vx_resp_account_set_presence_t vx_resp_account_set_presence_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_update_account_t_base_get(long j, vx_resp_account_update_account_t vx_resp_account_update_account_tVar);

    public static final native void vx_resp_account_update_account_t_base_set(long j, vx_resp_account_update_account_t vx_resp_account_update_account_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_account_web_call_t_base_get(long j, vx_resp_account_web_call_t vx_resp_account_web_call_tVar);

    public static final native void vx_resp_account_web_call_t_base_set(long j, vx_resp_account_web_call_t vx_resp_account_web_call_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native String vx_resp_account_web_call_t_content_get(long j, vx_resp_account_web_call_t vx_resp_account_web_call_tVar);

    public static final native int vx_resp_account_web_call_t_content_length_get(long j, vx_resp_account_web_call_t vx_resp_account_web_call_tVar);

    public static final native void vx_resp_account_web_call_t_content_length_set(long j, vx_resp_account_web_call_t vx_resp_account_web_call_tVar, int i);

    public static final native void vx_resp_account_web_call_t_content_set(long j, vx_resp_account_web_call_t vx_resp_account_web_call_tVar, String str);

    public static final native String vx_resp_account_web_call_t_content_type_get(long j, vx_resp_account_web_call_t vx_resp_account_web_call_tVar);

    public static final native void vx_resp_account_web_call_t_content_type_set(long j, vx_resp_account_web_call_t vx_resp_account_web_call_tVar, String str);

    public static final native long vx_resp_aux_capture_audio_start_t_base_get(long j, vx_resp_aux_capture_audio_start_t vx_resp_aux_capture_audio_start_tVar);

    public static final native void vx_resp_aux_capture_audio_start_t_base_set(long j, vx_resp_aux_capture_audio_start_t vx_resp_aux_capture_audio_start_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_capture_audio_stop_t_audioBufferPtr_get(long j, vx_resp_aux_capture_audio_stop_t vx_resp_aux_capture_audio_stop_tVar);

    public static final native void vx_resp_aux_capture_audio_stop_t_audioBufferPtr_set(long j, vx_resp_aux_capture_audio_stop_t vx_resp_aux_capture_audio_stop_tVar, long j2);

    public static final native long vx_resp_aux_capture_audio_stop_t_base_get(long j, vx_resp_aux_capture_audio_stop_t vx_resp_aux_capture_audio_stop_tVar);

    public static final native void vx_resp_aux_capture_audio_stop_t_base_set(long j, vx_resp_aux_capture_audio_stop_t vx_resp_aux_capture_audio_stop_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_connectivity_info_t_base_get(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar);

    public static final native void vx_resp_aux_connectivity_info_t_base_set(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native int vx_resp_aux_connectivity_info_t_count_get(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar);

    public static final native void vx_resp_aux_connectivity_info_t_count_set(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar, int i);

    public static final native int vx_resp_aux_connectivity_info_t_echo_port_get(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar);

    public static final native void vx_resp_aux_connectivity_info_t_echo_port_set(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar, int i);

    public static final native String vx_resp_aux_connectivity_info_t_echo_server_get(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar);

    public static final native void vx_resp_aux_connectivity_info_t_echo_server_set(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar, String str);

    public static final native int vx_resp_aux_connectivity_info_t_first_sip_port_get(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar);

    public static final native void vx_resp_aux_connectivity_info_t_first_sip_port_set(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar, int i);

    public static final native long vx_resp_aux_connectivity_info_t_get_test_results_item(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar, int i);

    public static final native int vx_resp_aux_connectivity_info_t_rtcp_port_get(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar);

    public static final native void vx_resp_aux_connectivity_info_t_rtcp_port_set(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar, int i);

    public static final native int vx_resp_aux_connectivity_info_t_rtp_port_get(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar);

    public static final native void vx_resp_aux_connectivity_info_t_rtp_port_set(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar, int i);

    public static final native int vx_resp_aux_connectivity_info_t_second_sip_port_get(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar);

    public static final native void vx_resp_aux_connectivity_info_t_second_sip_port_set(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar, int i);

    public static final native String vx_resp_aux_connectivity_info_t_stun_server_get(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar);

    public static final native void vx_resp_aux_connectivity_info_t_stun_server_set(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar, String str);

    public static final native long vx_resp_aux_connectivity_info_t_test_results_get(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar);

    public static final native void vx_resp_aux_connectivity_info_t_test_results_set(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar, long j2);

    public static final native int vx_resp_aux_connectivity_info_t_timeout_get(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar);

    public static final native void vx_resp_aux_connectivity_info_t_timeout_set(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar, int i);

    public static final native String vx_resp_aux_connectivity_info_t_well_known_ip_get(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar);

    public static final native void vx_resp_aux_connectivity_info_t_well_known_ip_set(long j, vx_resp_aux_connectivity_info_t vx_resp_aux_connectivity_info_tVar, String str);

    public static final native long vx_resp_aux_create_account_t_base_get(long j, vx_resp_aux_create_account_t vx_resp_aux_create_account_tVar);

    public static final native void vx_resp_aux_create_account_t_base_set(long j, vx_resp_aux_create_account_t vx_resp_aux_create_account_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_deactivate_account_t_base_get(long j, vx_resp_aux_deactivate_account_t vx_resp_aux_deactivate_account_tVar);

    public static final native void vx_resp_aux_deactivate_account_t_base_set(long j, vx_resp_aux_deactivate_account_t vx_resp_aux_deactivate_account_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_diagnostic_state_dump_t_base_get(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar);

    public static final native void vx_resp_aux_diagnostic_state_dump_t_base_set(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_diagnostic_state_dump_t_current_capture_device_get(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar);

    public static final native void vx_resp_aux_diagnostic_state_dump_t_current_capture_device_set(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar, long j2, vx_device_t vx_device_tVar);

    public static final native long vx_resp_aux_diagnostic_state_dump_t_current_render_device_get(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar);

    public static final native void vx_resp_aux_diagnostic_state_dump_t_current_render_device_set(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar, long j2, vx_device_t vx_device_tVar);

    public static final native long vx_resp_aux_diagnostic_state_dump_t_effective_capture_device_get(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar);

    public static final native void vx_resp_aux_diagnostic_state_dump_t_effective_capture_device_set(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar, long j2, vx_device_t vx_device_tVar);

    public static final native long vx_resp_aux_diagnostic_state_dump_t_effective_render_device_get(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar);

    public static final native void vx_resp_aux_diagnostic_state_dump_t_effective_render_device_set(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar, long j2, vx_device_t vx_device_tVar);

    public static final native long vx_resp_aux_diagnostic_state_dump_t_get_state_connectors_item(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar, int i);

    public static final native int vx_resp_aux_diagnostic_state_dump_t_state_connector_count_get(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar);

    public static final native void vx_resp_aux_diagnostic_state_dump_t_state_connector_count_set(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar, int i);

    public static final native long vx_resp_aux_diagnostic_state_dump_t_state_connectors_get(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar);

    public static final native void vx_resp_aux_diagnostic_state_dump_t_state_connectors_set(long j, vx_resp_aux_diagnostic_state_dump_t vx_resp_aux_diagnostic_state_dump_tVar, long j2);

    public static final native long vx_resp_aux_get_capture_devices_t_base_get(long j, vx_resp_aux_get_capture_devices_t vx_resp_aux_get_capture_devices_tVar);

    public static final native void vx_resp_aux_get_capture_devices_t_base_set(long j, vx_resp_aux_get_capture_devices_t vx_resp_aux_get_capture_devices_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_get_capture_devices_t_capture_devices_get(long j, vx_resp_aux_get_capture_devices_t vx_resp_aux_get_capture_devices_tVar);

    public static final native void vx_resp_aux_get_capture_devices_t_capture_devices_set(long j, vx_resp_aux_get_capture_devices_t vx_resp_aux_get_capture_devices_tVar, long j2);

    public static final native int vx_resp_aux_get_capture_devices_t_count_get(long j, vx_resp_aux_get_capture_devices_t vx_resp_aux_get_capture_devices_tVar);

    public static final native void vx_resp_aux_get_capture_devices_t_count_set(long j, vx_resp_aux_get_capture_devices_t vx_resp_aux_get_capture_devices_tVar, int i);

    public static final native long vx_resp_aux_get_capture_devices_t_current_capture_device_get(long j, vx_resp_aux_get_capture_devices_t vx_resp_aux_get_capture_devices_tVar);

    public static final native void vx_resp_aux_get_capture_devices_t_current_capture_device_set(long j, vx_resp_aux_get_capture_devices_t vx_resp_aux_get_capture_devices_tVar, long j2, vx_device_t vx_device_tVar);

    public static final native long vx_resp_aux_get_capture_devices_t_effective_capture_device_get(long j, vx_resp_aux_get_capture_devices_t vx_resp_aux_get_capture_devices_tVar);

    public static final native void vx_resp_aux_get_capture_devices_t_effective_capture_device_set(long j, vx_resp_aux_get_capture_devices_t vx_resp_aux_get_capture_devices_tVar, long j2, vx_device_t vx_device_tVar);

    public static final native long vx_resp_aux_get_capture_devices_t_get_capture_devices_item(long j, vx_resp_aux_get_capture_devices_t vx_resp_aux_get_capture_devices_tVar, int i);

    public static final native long vx_resp_aux_get_mic_level_t_base_get(long j, vx_resp_aux_get_mic_level_t vx_resp_aux_get_mic_level_tVar);

    public static final native void vx_resp_aux_get_mic_level_t_base_set(long j, vx_resp_aux_get_mic_level_t vx_resp_aux_get_mic_level_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native int vx_resp_aux_get_mic_level_t_level_get(long j, vx_resp_aux_get_mic_level_t vx_resp_aux_get_mic_level_tVar);

    public static final native void vx_resp_aux_get_mic_level_t_level_set(long j, vx_resp_aux_get_mic_level_t vx_resp_aux_get_mic_level_tVar, int i);

    public static final native long vx_resp_aux_get_render_devices_t_base_get(long j, vx_resp_aux_get_render_devices_t vx_resp_aux_get_render_devices_tVar);

    public static final native void vx_resp_aux_get_render_devices_t_base_set(long j, vx_resp_aux_get_render_devices_t vx_resp_aux_get_render_devices_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native int vx_resp_aux_get_render_devices_t_count_get(long j, vx_resp_aux_get_render_devices_t vx_resp_aux_get_render_devices_tVar);

    public static final native void vx_resp_aux_get_render_devices_t_count_set(long j, vx_resp_aux_get_render_devices_t vx_resp_aux_get_render_devices_tVar, int i);

    public static final native long vx_resp_aux_get_render_devices_t_current_render_device_get(long j, vx_resp_aux_get_render_devices_t vx_resp_aux_get_render_devices_tVar);

    public static final native void vx_resp_aux_get_render_devices_t_current_render_device_set(long j, vx_resp_aux_get_render_devices_t vx_resp_aux_get_render_devices_tVar, long j2, vx_device_t vx_device_tVar);

    public static final native long vx_resp_aux_get_render_devices_t_effective_render_device_get(long j, vx_resp_aux_get_render_devices_t vx_resp_aux_get_render_devices_tVar);

    public static final native void vx_resp_aux_get_render_devices_t_effective_render_device_set(long j, vx_resp_aux_get_render_devices_t vx_resp_aux_get_render_devices_tVar, long j2, vx_device_t vx_device_tVar);

    public static final native long vx_resp_aux_get_render_devices_t_get_render_devices_item(long j, vx_resp_aux_get_render_devices_t vx_resp_aux_get_render_devices_tVar, int i);

    public static final native long vx_resp_aux_get_render_devices_t_render_devices_get(long j, vx_resp_aux_get_render_devices_t vx_resp_aux_get_render_devices_tVar);

    public static final native void vx_resp_aux_get_render_devices_t_render_devices_set(long j, vx_resp_aux_get_render_devices_t vx_resp_aux_get_render_devices_tVar, long j2);

    public static final native long vx_resp_aux_get_speaker_level_t_base_get(long j, vx_resp_aux_get_speaker_level_t vx_resp_aux_get_speaker_level_tVar);

    public static final native void vx_resp_aux_get_speaker_level_t_base_set(long j, vx_resp_aux_get_speaker_level_t vx_resp_aux_get_speaker_level_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native int vx_resp_aux_get_speaker_level_t_level_get(long j, vx_resp_aux_get_speaker_level_t vx_resp_aux_get_speaker_level_tVar);

    public static final native void vx_resp_aux_get_speaker_level_t_level_set(long j, vx_resp_aux_get_speaker_level_t vx_resp_aux_get_speaker_level_tVar, int i);

    public static final native long vx_resp_aux_get_vad_properties_t_base_get(long j, vx_resp_aux_get_vad_properties_t vx_resp_aux_get_vad_properties_tVar);

    public static final native void vx_resp_aux_get_vad_properties_t_base_set(long j, vx_resp_aux_get_vad_properties_t vx_resp_aux_get_vad_properties_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native int vx_resp_aux_get_vad_properties_t_vad_hangover_get(long j, vx_resp_aux_get_vad_properties_t vx_resp_aux_get_vad_properties_tVar);

    public static final native void vx_resp_aux_get_vad_properties_t_vad_hangover_set(long j, vx_resp_aux_get_vad_properties_t vx_resp_aux_get_vad_properties_tVar, int i);

    public static final native int vx_resp_aux_get_vad_properties_t_vad_sensitivity_get(long j, vx_resp_aux_get_vad_properties_t vx_resp_aux_get_vad_properties_tVar);

    public static final native void vx_resp_aux_get_vad_properties_t_vad_sensitivity_set(long j, vx_resp_aux_get_vad_properties_t vx_resp_aux_get_vad_properties_tVar, int i);

    public static final native long vx_resp_aux_global_monitor_keyboard_mouse_t_base_get(long j, vx_resp_aux_global_monitor_keyboard_mouse_t vx_resp_aux_global_monitor_keyboard_mouse_tVar);

    public static final native void vx_resp_aux_global_monitor_keyboard_mouse_t_base_set(long j, vx_resp_aux_global_monitor_keyboard_mouse_t vx_resp_aux_global_monitor_keyboard_mouse_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_notify_application_state_change_t_base_get(long j, vx_resp_aux_notify_application_state_change_t vx_resp_aux_notify_application_state_change_tVar);

    public static final native void vx_resp_aux_notify_application_state_change_t_base_set(long j, vx_resp_aux_notify_application_state_change_t vx_resp_aux_notify_application_state_change_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_play_audio_buffer_t_base_get(long j, vx_resp_aux_play_audio_buffer_t vx_resp_aux_play_audio_buffer_tVar);

    public static final native void vx_resp_aux_play_audio_buffer_t_base_set(long j, vx_resp_aux_play_audio_buffer_t vx_resp_aux_play_audio_buffer_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_reactivate_account_t_base_get(long j, vx_resp_aux_reactivate_account_t vx_resp_aux_reactivate_account_tVar);

    public static final native void vx_resp_aux_reactivate_account_t_base_set(long j, vx_resp_aux_reactivate_account_t vx_resp_aux_reactivate_account_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_render_audio_modify_t_base_get(long j, vx_resp_aux_render_audio_modify_t vx_resp_aux_render_audio_modify_tVar);

    public static final native void vx_resp_aux_render_audio_modify_t_base_set(long j, vx_resp_aux_render_audio_modify_t vx_resp_aux_render_audio_modify_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_render_audio_start_t_base_get(long j, vx_resp_aux_render_audio_start_t vx_resp_aux_render_audio_start_tVar);

    public static final native void vx_resp_aux_render_audio_start_t_base_set(long j, vx_resp_aux_render_audio_start_t vx_resp_aux_render_audio_start_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_render_audio_stop_t_base_get(long j, vx_resp_aux_render_audio_stop_t vx_resp_aux_render_audio_stop_tVar);

    public static final native void vx_resp_aux_render_audio_stop_t_base_set(long j, vx_resp_aux_render_audio_stop_t vx_resp_aux_render_audio_stop_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_reset_password_t_base_get(long j, vx_resp_aux_reset_password_t vx_resp_aux_reset_password_tVar);

    public static final native void vx_resp_aux_reset_password_t_base_set(long j, vx_resp_aux_reset_password_t vx_resp_aux_reset_password_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_set_capture_device_t_base_get(long j, vx_resp_aux_set_capture_device_t vx_resp_aux_set_capture_device_tVar);

    public static final native void vx_resp_aux_set_capture_device_t_base_set(long j, vx_resp_aux_set_capture_device_t vx_resp_aux_set_capture_device_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_set_idle_timeout_t_base_get(long j, vx_resp_aux_set_idle_timeout_t vx_resp_aux_set_idle_timeout_tVar);

    public static final native void vx_resp_aux_set_idle_timeout_t_base_set(long j, vx_resp_aux_set_idle_timeout_t vx_resp_aux_set_idle_timeout_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_set_mic_level_t_base_get(long j, vx_resp_aux_set_mic_level_t vx_resp_aux_set_mic_level_tVar);

    public static final native void vx_resp_aux_set_mic_level_t_base_set(long j, vx_resp_aux_set_mic_level_t vx_resp_aux_set_mic_level_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_set_render_device_t_base_get(long j, vx_resp_aux_set_render_device_t vx_resp_aux_set_render_device_tVar);

    public static final native void vx_resp_aux_set_render_device_t_base_set(long j, vx_resp_aux_set_render_device_t vx_resp_aux_set_render_device_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_set_speaker_level_t_base_get(long j, vx_resp_aux_set_speaker_level_t vx_resp_aux_set_speaker_level_tVar);

    public static final native void vx_resp_aux_set_speaker_level_t_base_set(long j, vx_resp_aux_set_speaker_level_t vx_resp_aux_set_speaker_level_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_set_vad_properties_t_base_get(long j, vx_resp_aux_set_vad_properties_t vx_resp_aux_set_vad_properties_tVar);

    public static final native void vx_resp_aux_set_vad_properties_t_base_set(long j, vx_resp_aux_set_vad_properties_t vx_resp_aux_set_vad_properties_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_aux_start_buffer_capture_t_base_get(long j, vx_resp_aux_start_buffer_capture_t vx_resp_aux_start_buffer_capture_tVar);

    public static final native void vx_resp_aux_start_buffer_capture_t_base_set(long j, vx_resp_aux_start_buffer_capture_t vx_resp_aux_start_buffer_capture_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native String vx_resp_base_t_extended_status_info_get(long j, vx_resp_base_t vx_resp_base_tVar);

    public static final native void vx_resp_base_t_extended_status_info_set(long j, vx_resp_base_t vx_resp_base_tVar, String str);

    public static final native long vx_resp_base_t_message_get(long j, vx_resp_base_t vx_resp_base_tVar);

    public static final native void vx_resp_base_t_message_set(long j, vx_resp_base_t vx_resp_base_tVar, long j2, vx_message_base_t vx_message_base_tVar);

    public static final native long vx_resp_base_t_request_get(long j, vx_resp_base_t vx_resp_base_tVar);

    public static final native void vx_resp_base_t_request_set(long j, vx_resp_base_t vx_resp_base_tVar, long j2, vx_req_base_t vx_req_base_tVar);

    public static final native int vx_resp_base_t_return_code_get(long j, vx_resp_base_t vx_resp_base_tVar);

    public static final native void vx_resp_base_t_return_code_set(long j, vx_resp_base_t vx_resp_base_tVar, int i);

    public static final native int vx_resp_base_t_status_code_get(long j, vx_resp_base_t vx_resp_base_tVar);

    public static final native void vx_resp_base_t_status_code_set(long j, vx_resp_base_t vx_resp_base_tVar, int i);

    public static final native String vx_resp_base_t_status_string_get(long j, vx_resp_base_t vx_resp_base_tVar);

    public static final native void vx_resp_base_t_status_string_set(long j, vx_resp_base_t vx_resp_base_tVar, String str);

    public static final native int vx_resp_base_t_type_get(long j, vx_resp_base_t vx_resp_base_tVar);

    public static final native void vx_resp_base_t_type_set(long j, vx_resp_base_t vx_resp_base_tVar, int i);

    public static final native long vx_resp_channel_ban_user_t_base_get(long j, vx_resp_channel_ban_user_t vx_resp_channel_ban_user_tVar);

    public static final native void vx_resp_channel_ban_user_t_base_set(long j, vx_resp_channel_ban_user_t vx_resp_channel_ban_user_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native int vx_resp_channel_get_banned_users_t_banned_users_count_get(long j, vx_resp_channel_get_banned_users_t vx_resp_channel_get_banned_users_tVar);

    public static final native void vx_resp_channel_get_banned_users_t_banned_users_count_set(long j, vx_resp_channel_get_banned_users_t vx_resp_channel_get_banned_users_tVar, int i);

    public static final native long vx_resp_channel_get_banned_users_t_banned_users_get(long j, vx_resp_channel_get_banned_users_t vx_resp_channel_get_banned_users_tVar);

    public static final native void vx_resp_channel_get_banned_users_t_banned_users_set(long j, vx_resp_channel_get_banned_users_t vx_resp_channel_get_banned_users_tVar, long j2);

    public static final native long vx_resp_channel_get_banned_users_t_base_get(long j, vx_resp_channel_get_banned_users_t vx_resp_channel_get_banned_users_tVar);

    public static final native void vx_resp_channel_get_banned_users_t_base_set(long j, vx_resp_channel_get_banned_users_t vx_resp_channel_get_banned_users_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_channel_get_banned_users_t_get_banned_users_item(long j, vx_resp_channel_get_banned_users_t vx_resp_channel_get_banned_users_tVar, int i);

    public static final native long vx_resp_channel_kick_user_t_base_get(long j, vx_resp_channel_kick_user_t vx_resp_channel_kick_user_tVar);

    public static final native void vx_resp_channel_kick_user_t_base_set(long j, vx_resp_channel_kick_user_t vx_resp_channel_kick_user_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_channel_mute_all_users_t_base_get(long j, vx_resp_channel_mute_all_users_t vx_resp_channel_mute_all_users_tVar);

    public static final native void vx_resp_channel_mute_all_users_t_base_set(long j, vx_resp_channel_mute_all_users_t vx_resp_channel_mute_all_users_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_channel_mute_user_t_base_get(long j, vx_resp_channel_mute_user_t vx_resp_channel_mute_user_tVar);

    public static final native void vx_resp_channel_mute_user_t_base_set(long j, vx_resp_channel_mute_user_t vx_resp_channel_mute_user_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_channel_set_lock_mode_t_base_get(long j, vx_resp_channel_set_lock_mode_t vx_resp_channel_set_lock_mode_tVar);

    public static final native void vx_resp_channel_set_lock_mode_t_base_set(long j, vx_resp_channel_set_lock_mode_t vx_resp_channel_set_lock_mode_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_connector_create_t_base_get(long j, vx_resp_connector_create_t vx_resp_connector_create_tVar);

    public static final native void vx_resp_connector_create_t_base_set(long j, vx_resp_connector_create_t vx_resp_connector_create_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native String vx_resp_connector_create_t_connector_handle_get(long j, vx_resp_connector_create_t vx_resp_connector_create_tVar);

    public static final native void vx_resp_connector_create_t_connector_handle_set(long j, vx_resp_connector_create_t vx_resp_connector_create_tVar, String str);

    public static final native String vx_resp_connector_create_t_version_id_get(long j, vx_resp_connector_create_t vx_resp_connector_create_tVar);

    public static final native void vx_resp_connector_create_t_version_id_set(long j, vx_resp_connector_create_t vx_resp_connector_create_tVar, String str);

    public static final native long vx_resp_connector_get_local_audio_info_t_base_get(long j, vx_resp_connector_get_local_audio_info_t vx_resp_connector_get_local_audio_info_tVar);

    public static final native void vx_resp_connector_get_local_audio_info_t_base_set(long j, vx_resp_connector_get_local_audio_info_t vx_resp_connector_get_local_audio_info_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native int vx_resp_connector_get_local_audio_info_t_is_mic_muted_get(long j, vx_resp_connector_get_local_audio_info_t vx_resp_connector_get_local_audio_info_tVar);

    public static final native void vx_resp_connector_get_local_audio_info_t_is_mic_muted_set(long j, vx_resp_connector_get_local_audio_info_t vx_resp_connector_get_local_audio_info_tVar, int i);

    public static final native int vx_resp_connector_get_local_audio_info_t_is_speaker_muted_get(long j, vx_resp_connector_get_local_audio_info_t vx_resp_connector_get_local_audio_info_tVar);

    public static final native void vx_resp_connector_get_local_audio_info_t_is_speaker_muted_set(long j, vx_resp_connector_get_local_audio_info_t vx_resp_connector_get_local_audio_info_tVar, int i);

    public static final native int vx_resp_connector_get_local_audio_info_t_mic_volume_get(long j, vx_resp_connector_get_local_audio_info_t vx_resp_connector_get_local_audio_info_tVar);

    public static final native void vx_resp_connector_get_local_audio_info_t_mic_volume_set(long j, vx_resp_connector_get_local_audio_info_t vx_resp_connector_get_local_audio_info_tVar, int i);

    public static final native int vx_resp_connector_get_local_audio_info_t_speaker_volume_get(long j, vx_resp_connector_get_local_audio_info_t vx_resp_connector_get_local_audio_info_tVar);

    public static final native void vx_resp_connector_get_local_audio_info_t_speaker_volume_set(long j, vx_resp_connector_get_local_audio_info_t vx_resp_connector_get_local_audio_info_tVar, int i);

    public static final native long vx_resp_connector_initiate_shutdown_t_base_get(long j, vx_resp_connector_initiate_shutdown_t vx_resp_connector_initiate_shutdown_tVar);

    public static final native void vx_resp_connector_initiate_shutdown_t_base_set(long j, vx_resp_connector_initiate_shutdown_t vx_resp_connector_initiate_shutdown_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native String vx_resp_connector_initiate_shutdown_t_client_name_get(long j, vx_resp_connector_initiate_shutdown_t vx_resp_connector_initiate_shutdown_tVar);

    public static final native void vx_resp_connector_initiate_shutdown_t_client_name_set(long j, vx_resp_connector_initiate_shutdown_t vx_resp_connector_initiate_shutdown_tVar, String str);

    public static final native long vx_resp_connector_mute_local_mic_t_base_get(long j, vx_resp_connector_mute_local_mic_t vx_resp_connector_mute_local_mic_tVar);

    public static final native void vx_resp_connector_mute_local_mic_t_base_set(long j, vx_resp_connector_mute_local_mic_t vx_resp_connector_mute_local_mic_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_connector_mute_local_speaker_t_base_get(long j, vx_resp_connector_mute_local_speaker_t vx_resp_connector_mute_local_speaker_tVar);

    public static final native void vx_resp_connector_mute_local_speaker_t_base_set(long j, vx_resp_connector_mute_local_speaker_t vx_resp_connector_mute_local_speaker_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_connector_set_local_mic_volume_t_base_get(long j, vx_resp_connector_set_local_mic_volume_t vx_resp_connector_set_local_mic_volume_tVar);

    public static final native void vx_resp_connector_set_local_mic_volume_t_base_set(long j, vx_resp_connector_set_local_mic_volume_t vx_resp_connector_set_local_mic_volume_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_connector_set_local_speaker_volume_t_base_get(long j, vx_resp_connector_set_local_speaker_volume_t vx_resp_connector_set_local_speaker_volume_tVar);

    public static final native void vx_resp_connector_set_local_speaker_volume_t_base_set(long j, vx_resp_connector_set_local_speaker_volume_t vx_resp_connector_set_local_speaker_volume_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_channel_invite_user_t_base_get(long j, vx_resp_session_channel_invite_user_t vx_resp_session_channel_invite_user_tVar);

    public static final native void vx_resp_session_channel_invite_user_t_base_set(long j, vx_resp_session_channel_invite_user_t vx_resp_session_channel_invite_user_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_create_t_base_get(long j, vx_resp_session_create_t vx_resp_session_create_tVar);

    public static final native void vx_resp_session_create_t_base_set(long j, vx_resp_session_create_t vx_resp_session_create_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native String vx_resp_session_create_t_session_handle_get(long j, vx_resp_session_create_t vx_resp_session_create_tVar);

    public static final native void vx_resp_session_create_t_session_handle_set(long j, vx_resp_session_create_t vx_resp_session_create_tVar, String str);

    public static final native String vx_resp_session_create_t_sessiongroup_handle_get(long j, vx_resp_session_create_t vx_resp_session_create_tVar);

    public static final native void vx_resp_session_create_t_sessiongroup_handle_set(long j, vx_resp_session_create_t vx_resp_session_create_tVar, String str);

    public static final native long vx_resp_session_media_connect_t_base_get(long j, vx_resp_session_media_connect_t vx_resp_session_media_connect_tVar);

    public static final native void vx_resp_session_media_connect_t_base_set(long j, vx_resp_session_media_connect_t vx_resp_session_media_connect_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_media_disconnect_t_base_get(long j, vx_resp_session_media_disconnect_t vx_resp_session_media_disconnect_tVar);

    public static final native void vx_resp_session_media_disconnect_t_base_set(long j, vx_resp_session_media_disconnect_t vx_resp_session_media_disconnect_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_mute_local_speaker_t_base_get(long j, vx_resp_session_mute_local_speaker_t vx_resp_session_mute_local_speaker_tVar);

    public static final native void vx_resp_session_mute_local_speaker_t_base_set(long j, vx_resp_session_mute_local_speaker_t vx_resp_session_mute_local_speaker_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_send_dtmf_t_base_get(long j, vx_resp_session_send_dtmf_t vx_resp_session_send_dtmf_tVar);

    public static final native void vx_resp_session_send_dtmf_t_base_set(long j, vx_resp_session_send_dtmf_t vx_resp_session_send_dtmf_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_send_message_t_base_get(long j, vx_resp_session_send_message_t vx_resp_session_send_message_tVar);

    public static final native void vx_resp_session_send_message_t_base_set(long j, vx_resp_session_send_message_t vx_resp_session_send_message_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_send_notification_t_base_get(long j, vx_resp_session_send_notification_t vx_resp_session_send_notification_tVar);

    public static final native void vx_resp_session_send_notification_t_base_set(long j, vx_resp_session_send_notification_t vx_resp_session_send_notification_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_set_3d_position_t_base_get(long j, vx_resp_session_set_3d_position_t vx_resp_session_set_3d_position_tVar);

    public static final native void vx_resp_session_set_3d_position_t_base_set(long j, vx_resp_session_set_3d_position_t vx_resp_session_set_3d_position_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_set_local_speaker_volume_t_base_get(long j, vx_resp_session_set_local_speaker_volume_t vx_resp_session_set_local_speaker_volume_tVar);

    public static final native void vx_resp_session_set_local_speaker_volume_t_base_set(long j, vx_resp_session_set_local_speaker_volume_t vx_resp_session_set_local_speaker_volume_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_set_participant_mute_for_me_t_base_get(long j, vx_resp_session_set_participant_mute_for_me_t vx_resp_session_set_participant_mute_for_me_tVar);

    public static final native void vx_resp_session_set_participant_mute_for_me_t_base_set(long j, vx_resp_session_set_participant_mute_for_me_t vx_resp_session_set_participant_mute_for_me_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_set_participant_volume_for_me_t_base_get(long j, vx_resp_session_set_participant_volume_for_me_t vx_resp_session_set_participant_volume_for_me_tVar);

    public static final native void vx_resp_session_set_participant_volume_for_me_t_base_set(long j, vx_resp_session_set_participant_volume_for_me_t vx_resp_session_set_participant_volume_for_me_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_set_voice_font_t_base_get(long j, vx_resp_session_set_voice_font_t vx_resp_session_set_voice_font_tVar);

    public static final native void vx_resp_session_set_voice_font_t_base_set(long j, vx_resp_session_set_voice_font_t vx_resp_session_set_voice_font_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_terminate_t_base_get(long j, vx_resp_session_terminate_t vx_resp_session_terminate_tVar);

    public static final native void vx_resp_session_terminate_t_base_set(long j, vx_resp_session_terminate_t vx_resp_session_terminate_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_text_connect_t_base_get(long j, vx_resp_session_text_connect_t vx_resp_session_text_connect_tVar);

    public static final native void vx_resp_session_text_connect_t_base_set(long j, vx_resp_session_text_connect_t vx_resp_session_text_connect_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_session_text_disconnect_t_base_get(long j, vx_resp_session_text_disconnect_t vx_resp_session_text_disconnect_tVar);

    public static final native void vx_resp_session_text_disconnect_t_base_set(long j, vx_resp_session_text_disconnect_t vx_resp_session_text_disconnect_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_sessiongroup_add_session_t_base_get(long j, vx_resp_sessiongroup_add_session_t vx_resp_sessiongroup_add_session_tVar);

    public static final native void vx_resp_sessiongroup_add_session_t_base_set(long j, vx_resp_sessiongroup_add_session_t vx_resp_sessiongroup_add_session_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native String vx_resp_sessiongroup_add_session_t_session_handle_get(long j, vx_resp_sessiongroup_add_session_t vx_resp_sessiongroup_add_session_tVar);

    public static final native void vx_resp_sessiongroup_add_session_t_session_handle_set(long j, vx_resp_sessiongroup_add_session_t vx_resp_sessiongroup_add_session_tVar, String str);

    public static final native long vx_resp_sessiongroup_control_audio_injection_t_base_get(long j, vx_resp_sessiongroup_control_audio_injection_t vx_resp_sessiongroup_control_audio_injection_tVar);

    public static final native void vx_resp_sessiongroup_control_audio_injection_t_base_set(long j, vx_resp_sessiongroup_control_audio_injection_t vx_resp_sessiongroup_control_audio_injection_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_sessiongroup_control_playback_t_base_get(long j, vx_resp_sessiongroup_control_playback_t vx_resp_sessiongroup_control_playback_tVar);

    public static final native void vx_resp_sessiongroup_control_playback_t_base_set(long j, vx_resp_sessiongroup_control_playback_t vx_resp_sessiongroup_control_playback_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_sessiongroup_control_recording_t_base_get(long j, vx_resp_sessiongroup_control_recording_t vx_resp_sessiongroup_control_recording_tVar);

    public static final native void vx_resp_sessiongroup_control_recording_t_base_set(long j, vx_resp_sessiongroup_control_recording_t vx_resp_sessiongroup_control_recording_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_sessiongroup_create_t_base_get(long j, vx_resp_sessiongroup_create_t vx_resp_sessiongroup_create_tVar);

    public static final native void vx_resp_sessiongroup_create_t_base_set(long j, vx_resp_sessiongroup_create_t vx_resp_sessiongroup_create_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native String vx_resp_sessiongroup_create_t_sessiongroup_handle_get(long j, vx_resp_sessiongroup_create_t vx_resp_sessiongroup_create_tVar);

    public static final native void vx_resp_sessiongroup_create_t_sessiongroup_handle_set(long j, vx_resp_sessiongroup_create_t vx_resp_sessiongroup_create_tVar, String str);

    public static final native long vx_resp_sessiongroup_get_stats_t_base_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_base_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native String vx_resp_sessiongroup_get_stats_t_call_id_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_call_id_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, String str);

    public static final native int vx_resp_sessiongroup_get_stats_t_current_bars_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_current_bars_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, int i);

    public static final native int vx_resp_sessiongroup_get_stats_t_incoming_discarded_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_incoming_discarded_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, int i);

    public static final native int vx_resp_sessiongroup_get_stats_t_incoming_expected_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_incoming_expected_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, int i);

    public static final native int vx_resp_sessiongroup_get_stats_t_incoming_out_of_time_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_incoming_out_of_time_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, int i);

    public static final native int vx_resp_sessiongroup_get_stats_t_incoming_packetloss_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_incoming_packetloss_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, int i);

    public static final native int vx_resp_sessiongroup_get_stats_t_incoming_received_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_incoming_received_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, int i);

    public static final native int vx_resp_sessiongroup_get_stats_t_insufficient_bandwidth_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_insufficient_bandwidth_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, int i);

    public static final native int vx_resp_sessiongroup_get_stats_t_max_bars_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_max_bars_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, int i);

    public static final native int vx_resp_sessiongroup_get_stats_t_min_bars_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_min_bars_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, int i);

    public static final native int vx_resp_sessiongroup_get_stats_t_outgoing_sent_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_outgoing_sent_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, int i);

    public static final native int vx_resp_sessiongroup_get_stats_t_pk_loss_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_pk_loss_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, int i);

    public static final native int vx_resp_sessiongroup_get_stats_t_render_device_errors_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_render_device_errors_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, int i);

    public static final native int vx_resp_sessiongroup_get_stats_t_render_device_overruns_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_render_device_overruns_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, int i);

    public static final native int vx_resp_sessiongroup_get_stats_t_render_device_underruns_get(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar);

    public static final native void vx_resp_sessiongroup_get_stats_t_render_device_underruns_set(long j, vx_resp_sessiongroup_get_stats_t vx_resp_sessiongroup_get_stats_tVar, int i);

    public static final native long vx_resp_sessiongroup_remove_session_t_base_get(long j, vx_resp_sessiongroup_remove_session_t vx_resp_sessiongroup_remove_session_tVar);

    public static final native void vx_resp_sessiongroup_remove_session_t_base_set(long j, vx_resp_sessiongroup_remove_session_t vx_resp_sessiongroup_remove_session_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_sessiongroup_reset_focus_t_base_get(long j, vx_resp_sessiongroup_reset_focus_t vx_resp_sessiongroup_reset_focus_tVar);

    public static final native void vx_resp_sessiongroup_reset_focus_t_base_set(long j, vx_resp_sessiongroup_reset_focus_t vx_resp_sessiongroup_reset_focus_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_sessiongroup_set_focus_t_base_get(long j, vx_resp_sessiongroup_set_focus_t vx_resp_sessiongroup_set_focus_tVar);

    public static final native void vx_resp_sessiongroup_set_focus_t_base_set(long j, vx_resp_sessiongroup_set_focus_t vx_resp_sessiongroup_set_focus_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_sessiongroup_set_playback_options_t_base_get(long j, vx_resp_sessiongroup_set_playback_options_t vx_resp_sessiongroup_set_playback_options_tVar);

    public static final native void vx_resp_sessiongroup_set_playback_options_t_base_set(long j, vx_resp_sessiongroup_set_playback_options_t vx_resp_sessiongroup_set_playback_options_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_sessiongroup_set_session_3d_position_t_base_get(long j, vx_resp_sessiongroup_set_session_3d_position_t vx_resp_sessiongroup_set_session_3d_position_tVar);

    public static final native void vx_resp_sessiongroup_set_session_3d_position_t_base_set(long j, vx_resp_sessiongroup_set_session_3d_position_t vx_resp_sessiongroup_set_session_3d_position_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_sessiongroup_set_tx_all_sessions_t_base_get(long j, vx_resp_sessiongroup_set_tx_all_sessions_t vx_resp_sessiongroup_set_tx_all_sessions_tVar);

    public static final native void vx_resp_sessiongroup_set_tx_all_sessions_t_base_set(long j, vx_resp_sessiongroup_set_tx_all_sessions_t vx_resp_sessiongroup_set_tx_all_sessions_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_sessiongroup_set_tx_no_session_t_base_get(long j, vx_resp_sessiongroup_set_tx_no_session_t vx_resp_sessiongroup_set_tx_no_session_tVar);

    public static final native void vx_resp_sessiongroup_set_tx_no_session_t_base_set(long j, vx_resp_sessiongroup_set_tx_no_session_t vx_resp_sessiongroup_set_tx_no_session_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_sessiongroup_set_tx_session_t_base_get(long j, vx_resp_sessiongroup_set_tx_session_t vx_resp_sessiongroup_set_tx_session_tVar);

    public static final native void vx_resp_sessiongroup_set_tx_session_t_base_set(long j, vx_resp_sessiongroup_set_tx_session_t vx_resp_sessiongroup_set_tx_session_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_sessiongroup_terminate_t_base_get(long j, vx_resp_sessiongroup_terminate_t vx_resp_sessiongroup_terminate_tVar);

    public static final native void vx_resp_sessiongroup_terminate_t_base_set(long j, vx_resp_sessiongroup_terminate_t vx_resp_sessiongroup_terminate_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native long vx_resp_sessiongroup_unset_focus_t_base_get(long j, vx_resp_sessiongroup_unset_focus_t vx_resp_sessiongroup_unset_focus_tVar);

    public static final native void vx_resp_sessiongroup_unset_focus_t_base_set(long j, vx_resp_sessiongroup_unset_focus_t vx_resp_sessiongroup_unset_focus_tVar, long j2, vx_resp_base_t vx_resp_base_tVar);

    public static final native void vx_response_to_xml(long j, long j2);

    public static final native int vx_sdk_config_t_allow_shared_capture_devices_get(long j, vx_sdk_config_t vx_sdk_config_tVar);

    public static final native void vx_sdk_config_t_allow_shared_capture_devices_set(long j, vx_sdk_config_t vx_sdk_config_tVar, int i);

    public static final native String vx_sdk_config_t_app_id_get(long j, vx_sdk_config_t vx_sdk_config_tVar);

    public static final native void vx_sdk_config_t_app_id_set(long j, vx_sdk_config_t vx_sdk_config_tVar, String str);

    public static final native String vx_sdk_config_t_cert_data_dir_get(long j, vx_sdk_config_t vx_sdk_config_tVar);

    public static final native void vx_sdk_config_t_cert_data_dir_set(long j, vx_sdk_config_t vx_sdk_config_tVar, String str);

    public static final native int vx_sdk_config_t_max_logins_per_user_get(long j, vx_sdk_config_t vx_sdk_config_tVar);

    public static final native void vx_sdk_config_t_max_logins_per_user_set(long j, vx_sdk_config_t vx_sdk_config_tVar, int i);

    public static final native int vx_sdk_config_t_num_codec_threads_get(long j, vx_sdk_config_t vx_sdk_config_tVar);

    public static final native void vx_sdk_config_t_num_codec_threads_set(long j, vx_sdk_config_t vx_sdk_config_tVar, int i);

    public static final native int vx_sdk_config_t_num_voice_threads_get(long j, vx_sdk_config_t vx_sdk_config_tVar);

    public static final native void vx_sdk_config_t_num_voice_threads_set(long j, vx_sdk_config_t vx_sdk_config_tVar, int i);

    public static final native int vx_sdk_config_t_num_web_threads_get(long j, vx_sdk_config_t vx_sdk_config_tVar);

    public static final native void vx_sdk_config_t_num_web_threads_set(long j, vx_sdk_config_t vx_sdk_config_tVar, int i);

    public static final native int vx_sdk_config_t_render_source_initial_buffer_count_get(long j, vx_sdk_config_t vx_sdk_config_tVar);

    public static final native void vx_sdk_config_t_render_source_initial_buffer_count_set(long j, vx_sdk_config_t vx_sdk_config_tVar, int i);

    public static final native int vx_sdk_config_t_render_source_queue_depth_max_get(long j, vx_sdk_config_t vx_sdk_config_tVar);

    public static final native void vx_sdk_config_t_render_source_queue_depth_max_set(long j, vx_sdk_config_t vx_sdk_config_tVar, int i);

    public static final native int vx_sdk_config_t_upstream_jitter_frame_count_get(long j, vx_sdk_config_t vx_sdk_config_tVar);

    public static final native void vx_sdk_config_t_upstream_jitter_frame_count_set(long j, vx_sdk_config_t vx_sdk_config_tVar, int i);

    public static final native int vx_set_cert_data(String str);

    public static final native int vx_set_cert_data_dir(String str);

    public static final native void vx_set_crash_dump_generation_enabled(int i);

    public static final native int vx_set_out_of_process_server_address(String str, int i);

    public static final native int vx_set_preferred_codec(int i);

    public static final native double vx_stat_sample_t_last_get(long j, vx_stat_sample_t vx_stat_sample_tVar);

    public static final native void vx_stat_sample_t_last_set(long j, vx_stat_sample_t vx_stat_sample_tVar, double d);

    public static final native double vx_stat_sample_t_max_get(long j, vx_stat_sample_t vx_stat_sample_tVar);

    public static final native void vx_stat_sample_t_max_set(long j, vx_stat_sample_t vx_stat_sample_tVar, double d);

    public static final native double vx_stat_sample_t_mean_get(long j, vx_stat_sample_t vx_stat_sample_tVar);

    public static final native void vx_stat_sample_t_mean_set(long j, vx_stat_sample_t vx_stat_sample_tVar, double d);

    public static final native double vx_stat_sample_t_min_get(long j, vx_stat_sample_t vx_stat_sample_tVar);

    public static final native void vx_stat_sample_t_min_set(long j, vx_stat_sample_t vx_stat_sample_tVar, double d);

    public static final native double vx_stat_sample_t_sample_count_get(long j, vx_stat_sample_t vx_stat_sample_tVar);

    public static final native void vx_stat_sample_t_sample_count_set(long j, vx_stat_sample_t vx_stat_sample_tVar, double d);

    public static final native double vx_stat_sample_t_stddev_get(long j, vx_stat_sample_t vx_stat_sample_tVar);

    public static final native void vx_stat_sample_t_stddev_set(long j, vx_stat_sample_t vx_stat_sample_tVar, double d);

    public static final native double vx_stat_sample_t_sum_get(long j, vx_stat_sample_t vx_stat_sample_tVar);

    public static final native double vx_stat_sample_t_sum_of_squares_get(long j, vx_stat_sample_t vx_stat_sample_tVar);

    public static final native void vx_stat_sample_t_sum_of_squares_set(long j, vx_stat_sample_t vx_stat_sample_tVar, double d);

    public static final native void vx_stat_sample_t_sum_set(long j, vx_stat_sample_t vx_stat_sample_tVar, double d);

    public static final native int vx_stat_thread_t_count_poll_gte_25ms_get(long j, vx_stat_thread_t vx_stat_thread_tVar);

    public static final native void vx_stat_thread_t_count_poll_gte_25ms_set(long j, vx_stat_thread_t vx_stat_thread_tVar, int i);

    public static final native int vx_stat_thread_t_count_poll_lt_10ms_get(long j, vx_stat_thread_t vx_stat_thread_tVar);

    public static final native void vx_stat_thread_t_count_poll_lt_10ms_set(long j, vx_stat_thread_t vx_stat_thread_tVar, int i);

    public static final native int vx_stat_thread_t_count_poll_lt_16ms_get(long j, vx_stat_thread_t vx_stat_thread_tVar);

    public static final native void vx_stat_thread_t_count_poll_lt_16ms_set(long j, vx_stat_thread_t vx_stat_thread_tVar, int i);

    public static final native int vx_stat_thread_t_count_poll_lt_1ms_get(long j, vx_stat_thread_t vx_stat_thread_tVar);

    public static final native void vx_stat_thread_t_count_poll_lt_1ms_set(long j, vx_stat_thread_t vx_stat_thread_tVar, int i);

    public static final native int vx_stat_thread_t_count_poll_lt_20ms_get(long j, vx_stat_thread_t vx_stat_thread_tVar);

    public static final native void vx_stat_thread_t_count_poll_lt_20ms_set(long j, vx_stat_thread_t vx_stat_thread_tVar, int i);

    public static final native int vx_stat_thread_t_count_poll_lt_25ms_get(long j, vx_stat_thread_t vx_stat_thread_tVar);

    public static final native void vx_stat_thread_t_count_poll_lt_25ms_set(long j, vx_stat_thread_t vx_stat_thread_tVar, int i);

    public static final native int vx_stat_thread_t_count_poll_lt_5ms_get(long j, vx_stat_thread_t vx_stat_thread_tVar);

    public static final native void vx_stat_thread_t_count_poll_lt_5ms_set(long j, vx_stat_thread_t vx_stat_thread_tVar, int i);

    public static final native int vx_stat_thread_t_interval_get(long j, vx_stat_thread_t vx_stat_thread_tVar);

    public static final native void vx_stat_thread_t_interval_set(long j, vx_stat_thread_t vx_stat_thread_tVar, int i);

    public static final native void vx_state_account_create(long j);

    public static final native void vx_state_account_free(long j, vx_state_account_t vx_state_account_tVar);

    public static final native void vx_state_account_list_create(int i, long j);

    public static final native void vx_state_account_list_free(long j, int i);

    public static final native String vx_state_account_t_account_handle_get(long j, vx_state_account_t vx_state_account_tVar);

    public static final native void vx_state_account_t_account_handle_set(long j, vx_state_account_t vx_state_account_tVar, String str);

    public static final native String vx_state_account_t_account_uri_get(long j, vx_state_account_t vx_state_account_tVar);

    public static final native void vx_state_account_t_account_uri_set(long j, vx_state_account_t vx_state_account_tVar, String str);

    public static final native String vx_state_account_t_display_name_get(long j, vx_state_account_t vx_state_account_tVar);

    public static final native void vx_state_account_t_display_name_set(long j, vx_state_account_t vx_state_account_tVar, String str);

    public static final native long vx_state_account_t_get_state_sessiongroups_item(long j, vx_state_account_t vx_state_account_tVar, int i);

    public static final native int vx_state_account_t_is_anonymous_login_get(long j, vx_state_account_t vx_state_account_tVar);

    public static final native void vx_state_account_t_is_anonymous_login_set(long j, vx_state_account_t vx_state_account_tVar, int i);

    public static final native long vx_state_account_t_state_buddies_get(long j, vx_state_account_t vx_state_account_tVar);

    public static final native void vx_state_account_t_state_buddies_set(long j, vx_state_account_t vx_state_account_tVar, long j2);

    public static final native int vx_state_account_t_state_buddy_count_get(long j, vx_state_account_t vx_state_account_tVar);

    public static final native void vx_state_account_t_state_buddy_count_set(long j, vx_state_account_t vx_state_account_tVar, int i);

    public static final native int vx_state_account_t_state_buddy_group_count_get(long j, vx_state_account_t vx_state_account_tVar);

    public static final native void vx_state_account_t_state_buddy_group_count_set(long j, vx_state_account_t vx_state_account_tVar, int i);

    public static final native long vx_state_account_t_state_buddy_groups_get(long j, vx_state_account_t vx_state_account_tVar);

    public static final native void vx_state_account_t_state_buddy_groups_set(long j, vx_state_account_t vx_state_account_tVar, long j2);

    public static final native int vx_state_account_t_state_get(long j, vx_state_account_t vx_state_account_tVar);

    public static final native int vx_state_account_t_state_sessiongroups_count_get(long j, vx_state_account_t vx_state_account_tVar);

    public static final native void vx_state_account_t_state_sessiongroups_count_set(long j, vx_state_account_t vx_state_account_tVar, int i);

    public static final native long vx_state_account_t_state_sessiongroups_get(long j, vx_state_account_t vx_state_account_tVar);

    public static final native void vx_state_account_t_state_sessiongroups_set(long j, vx_state_account_t vx_state_account_tVar, long j2);

    public static final native void vx_state_account_t_state_set(long j, vx_state_account_t vx_state_account_tVar, int i);

    public static final native void vx_state_buddy_contact_create(long j);

    public static final native void vx_state_buddy_contact_free(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar);

    public static final native void vx_state_buddy_contact_list_create(int i, long j);

    public static final native void vx_state_buddy_contact_list_free(long j, int i);

    public static final native String vx_state_buddy_contact_t_application_get(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar);

    public static final native void vx_state_buddy_contact_t_application_set(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar, String str);

    public static final native String vx_state_buddy_contact_t_contact_get(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar);

    public static final native void vx_state_buddy_contact_t_contact_set(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar, String str);

    public static final native String vx_state_buddy_contact_t_custom_message_get(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar);

    public static final native void vx_state_buddy_contact_t_custom_message_set(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar, String str);

    public static final native String vx_state_buddy_contact_t_display_name_get(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar);

    public static final native void vx_state_buddy_contact_t_display_name_set(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar, String str);

    public static final native String vx_state_buddy_contact_t_id_get(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar);

    public static final native void vx_state_buddy_contact_t_id_set(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar, String str);

    public static final native int vx_state_buddy_contact_t_presence_get(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar);

    public static final native void vx_state_buddy_contact_t_presence_set(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar, int i);

    public static final native String vx_state_buddy_contact_t_priority_get(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar);

    public static final native void vx_state_buddy_contact_t_priority_set(long j, vx_state_buddy_contact_t vx_state_buddy_contact_tVar, String str);

    public static final native void vx_state_buddy_create(long j);

    public static final native void vx_state_buddy_free(long j, vx_state_buddy_t vx_state_buddy_tVar);

    public static final native void vx_state_buddy_group_create(long j);

    public static final native void vx_state_buddy_group_free(long j, vx_state_buddy_group_t vx_state_buddy_group_tVar);

    public static final native void vx_state_buddy_group_list_create(int i, long j);

    public static final native void vx_state_buddy_group_list_free(long j, int i);

    public static final native String vx_state_buddy_group_t_group_data_get(long j, vx_state_buddy_group_t vx_state_buddy_group_tVar);

    public static final native void vx_state_buddy_group_t_group_data_set(long j, vx_state_buddy_group_t vx_state_buddy_group_tVar, String str);

    public static final native int vx_state_buddy_group_t_group_id_get(long j, vx_state_buddy_group_t vx_state_buddy_group_tVar);

    public static final native void vx_state_buddy_group_t_group_id_set(long j, vx_state_buddy_group_t vx_state_buddy_group_tVar, int i);

    public static final native String vx_state_buddy_group_t_group_name_get(long j, vx_state_buddy_group_t vx_state_buddy_group_tVar);

    public static final native void vx_state_buddy_group_t_group_name_set(long j, vx_state_buddy_group_t vx_state_buddy_group_tVar, String str);

    public static final native void vx_state_buddy_list_create(int i, long j);

    public static final native void vx_state_buddy_list_free(long j, int i);

    public static final native String vx_state_buddy_t_buddy_data_get(long j, vx_state_buddy_t vx_state_buddy_tVar);

    public static final native void vx_state_buddy_t_buddy_data_set(long j, vx_state_buddy_t vx_state_buddy_tVar, String str);

    public static final native String vx_state_buddy_t_buddy_uri_get(long j, vx_state_buddy_t vx_state_buddy_tVar);

    public static final native void vx_state_buddy_t_buddy_uri_set(long j, vx_state_buddy_t vx_state_buddy_tVar, String str);

    public static final native String vx_state_buddy_t_display_name_get(long j, vx_state_buddy_t vx_state_buddy_tVar);

    public static final native void vx_state_buddy_t_display_name_set(long j, vx_state_buddy_t vx_state_buddy_tVar, String str);

    public static final native int vx_state_buddy_t_parent_group_id_get(long j, vx_state_buddy_t vx_state_buddy_tVar);

    public static final native void vx_state_buddy_t_parent_group_id_set(long j, vx_state_buddy_t vx_state_buddy_tVar, int i);

    public static final native int vx_state_buddy_t_state_buddy_contact_count_get(long j, vx_state_buddy_t vx_state_buddy_tVar);

    public static final native void vx_state_buddy_t_state_buddy_contact_count_set(long j, vx_state_buddy_t vx_state_buddy_tVar, int i);

    public static final native long vx_state_buddy_t_state_buddy_contacts_get(long j, vx_state_buddy_t vx_state_buddy_tVar);

    public static final native void vx_state_buddy_t_state_buddy_contacts_set(long j, vx_state_buddy_t vx_state_buddy_tVar, long j2);

    public static final native void vx_state_connector_create(long j);

    public static final native void vx_state_connector_free(long j, vx_state_connector_t vx_state_connector_tVar);

    public static final native void vx_state_connector_list_create(int i, long j);

    public static final native void vx_state_connector_list_free(long j, int i);

    public static final native String vx_state_connector_t_connector_handle_get(long j, vx_state_connector_t vx_state_connector_tVar);

    public static final native void vx_state_connector_t_connector_handle_set(long j, vx_state_connector_t vx_state_connector_tVar, String str);

    public static final native long vx_state_connector_t_get_state_accounts_item(long j, vx_state_connector_t vx_state_connector_tVar, int i);

    public static final native int vx_state_connector_t_mic_mute_get(long j, vx_state_connector_t vx_state_connector_tVar);

    public static final native void vx_state_connector_t_mic_mute_set(long j, vx_state_connector_t vx_state_connector_tVar, int i);

    public static final native int vx_state_connector_t_mic_vol_get(long j, vx_state_connector_t vx_state_connector_tVar);

    public static final native void vx_state_connector_t_mic_vol_set(long j, vx_state_connector_t vx_state_connector_tVar, int i);

    public static final native int vx_state_connector_t_speaker_mute_get(long j, vx_state_connector_t vx_state_connector_tVar);

    public static final native void vx_state_connector_t_speaker_mute_set(long j, vx_state_connector_t vx_state_connector_tVar, int i);

    public static final native int vx_state_connector_t_speaker_vol_get(long j, vx_state_connector_t vx_state_connector_tVar);

    public static final native void vx_state_connector_t_speaker_vol_set(long j, vx_state_connector_t vx_state_connector_tVar, int i);

    public static final native int vx_state_connector_t_state_accounts_count_get(long j, vx_state_connector_t vx_state_connector_tVar);

    public static final native void vx_state_connector_t_state_accounts_count_set(long j, vx_state_connector_t vx_state_connector_tVar, int i);

    public static final native long vx_state_connector_t_state_accounts_get(long j, vx_state_connector_t vx_state_connector_tVar);

    public static final native void vx_state_connector_t_state_accounts_set(long j, vx_state_connector_t vx_state_connector_tVar, long j2);

    public static final native void vx_state_participant_create(long j);

    public static final native void vx_state_participant_free(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_list_create(int i, long j);

    public static final native void vx_state_participant_list_free(long j, int i);

    public static final native String vx_state_participant_t_display_name_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_display_name_set(long j, vx_state_participant_t vx_state_participant_tVar, String str);

    public static final native double vx_state_participant_t_energy_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_energy_set(long j, vx_state_participant_t vx_state_participant_tVar, double d);

    public static final native int vx_state_participant_t_is_anonymous_login_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_is_anonymous_login_set(long j, vx_state_participant_t vx_state_participant_tVar, int i);

    public static final native int vx_state_participant_t_is_audio_enabled_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_is_audio_enabled_set(long j, vx_state_participant_t vx_state_participant_tVar, int i);

    public static final native int vx_state_participant_t_is_audio_moderator_muted_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_is_audio_moderator_muted_set(long j, vx_state_participant_t vx_state_participant_tVar, int i);

    public static final native int vx_state_participant_t_is_audio_muted_for_me_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_is_audio_muted_for_me_set(long j, vx_state_participant_t vx_state_participant_tVar, int i);

    public static final native int vx_state_participant_t_is_hand_raised_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_is_hand_raised_set(long j, vx_state_participant_t vx_state_participant_tVar, int i);

    public static final native int vx_state_participant_t_is_speaking_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_is_speaking_set(long j, vx_state_participant_t vx_state_participant_tVar, int i);

    public static final native int vx_state_participant_t_is_text_enabled_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_is_text_enabled_set(long j, vx_state_participant_t vx_state_participant_tVar, int i);

    public static final native int vx_state_participant_t_is_text_moderator_muted_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_is_text_moderator_muted_set(long j, vx_state_participant_t vx_state_participant_tVar, int i);

    public static final native int vx_state_participant_t_is_text_muted_for_me_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_is_text_muted_for_me_set(long j, vx_state_participant_t vx_state_participant_tVar, int i);

    public static final native int vx_state_participant_t_is_typing_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_is_typing_set(long j, vx_state_participant_t vx_state_participant_tVar, int i);

    public static final native int vx_state_participant_t_type_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_type_set(long j, vx_state_participant_t vx_state_participant_tVar, int i);

    public static final native String vx_state_participant_t_uri_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_uri_set(long j, vx_state_participant_t vx_state_participant_tVar, String str);

    public static final native int vx_state_participant_t_volume_get(long j, vx_state_participant_t vx_state_participant_tVar);

    public static final native void vx_state_participant_t_volume_set(long j, vx_state_participant_t vx_state_participant_tVar, int i);

    public static final native void vx_state_session_create(long j);

    public static final native void vx_state_session_free(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_list_create(int i, long j);

    public static final native void vx_state_session_list_free(long j, int i);

    public static final native String vx_state_session_t_durable_media_id_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_durable_media_id_set(long j, vx_state_session_t vx_state_session_tVar, String str);

    public static final native long vx_state_session_t_get_state_participants_item(long j, vx_state_session_t vx_state_session_tVar, int i);

    public static final native int vx_state_session_t_has_audio_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_has_audio_set(long j, vx_state_session_t vx_state_session_tVar, int i);

    public static final native int vx_state_session_t_has_text_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_has_text_set(long j, vx_state_session_t vx_state_session_tVar, int i);

    public static final native int vx_state_session_t_is_audio_muted_for_me_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_is_audio_muted_for_me_set(long j, vx_state_session_t vx_state_session_tVar, int i);

    public static final native int vx_state_session_t_is_connected_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_is_connected_set(long j, vx_state_session_t vx_state_session_tVar, int i);

    public static final native int vx_state_session_t_is_focused_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_is_focused_set(long j, vx_state_session_t vx_state_session_tVar, int i);

    public static final native int vx_state_session_t_is_incoming_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_is_incoming_set(long j, vx_state_session_t vx_state_session_tVar, int i);

    public static final native int vx_state_session_t_is_positional_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_is_positional_set(long j, vx_state_session_t vx_state_session_tVar, int i);

    public static final native int vx_state_session_t_is_text_muted_for_me_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_is_text_muted_for_me_set(long j, vx_state_session_t vx_state_session_tVar, int i);

    public static final native int vx_state_session_t_is_transmitting_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_is_transmitting_set(long j, vx_state_session_t vx_state_session_tVar, int i);

    public static final native String vx_state_session_t_name_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_name_set(long j, vx_state_session_t vx_state_session_tVar, String str);

    public static final native int vx_state_session_t_session_font_id_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_session_font_id_set(long j, vx_state_session_t vx_state_session_tVar, int i);

    public static final native String vx_state_session_t_session_handle_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_session_handle_set(long j, vx_state_session_t vx_state_session_tVar, String str);

    public static final native int vx_state_session_t_state_participant_count_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_state_participant_count_set(long j, vx_state_session_t vx_state_session_tVar, int i);

    public static final native long vx_state_session_t_state_participants_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_state_participants_set(long j, vx_state_session_t vx_state_session_tVar, long j2);

    public static final native String vx_state_session_t_uri_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_uri_set(long j, vx_state_session_t vx_state_session_tVar, String str);

    public static final native int vx_state_session_t_volume_get(long j, vx_state_session_t vx_state_session_tVar);

    public static final native void vx_state_session_t_volume_set(long j, vx_state_session_t vx_state_session_tVar, int i);

    public static final native void vx_state_sessiongroup_create(long j);

    public static final native void vx_state_sessiongroup_free(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar);

    public static final native void vx_state_sessiongroup_list_create(int i, long j);

    public static final native void vx_state_sessiongroup_list_free(long j, int i);

    public static final native int vx_state_sessiongroup_t_current_playback_mode_get(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar);

    public static final native void vx_state_sessiongroup_t_current_playback_mode_set(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar, int i);

    public static final native double vx_state_sessiongroup_t_current_playback_speed_get(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar);

    public static final native void vx_state_sessiongroup_t_current_playback_speed_set(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar, double d);

    public static final native String vx_state_sessiongroup_t_current_recording_filename_get(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar);

    public static final native void vx_state_sessiongroup_t_current_recording_filename_set(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar, String str);

    public static final native int vx_state_sessiongroup_t_first_loop_frame_get(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar);

    public static final native void vx_state_sessiongroup_t_first_loop_frame_set(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar, int i);

    public static final native long vx_state_sessiongroup_t_get_state_sessions_item(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar, int i);

    public static final native int vx_state_sessiongroup_t_in_delayed_playback_get(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar);

    public static final native void vx_state_sessiongroup_t_in_delayed_playback_set(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar, int i);

    public static final native int vx_state_sessiongroup_t_last_loop_frame_played_get(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar);

    public static final native void vx_state_sessiongroup_t_last_loop_frame_played_set(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar, int i);

    public static final native int vx_state_sessiongroup_t_loop_buffer_capacity_get(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar);

    public static final native void vx_state_sessiongroup_t_loop_buffer_capacity_set(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar, int i);

    public static final native int vx_state_sessiongroup_t_playback_paused_get(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar);

    public static final native void vx_state_sessiongroup_t_playback_paused_set(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar, int i);

    public static final native String vx_state_sessiongroup_t_sessiongroup_handle_get(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar);

    public static final native void vx_state_sessiongroup_t_sessiongroup_handle_set(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar, String str);

    public static final native int vx_state_sessiongroup_t_state_sessions_count_get(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar);

    public static final native void vx_state_sessiongroup_t_state_sessions_count_set(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar, int i);

    public static final native long vx_state_sessiongroup_t_state_sessions_get(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar);

    public static final native void vx_state_sessiongroup_t_state_sessions_set(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar, long j2);

    public static final native int vx_state_sessiongroup_t_total_loop_frames_captured_get(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar);

    public static final native void vx_state_sessiongroup_t_total_loop_frames_captured_set(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar, int i);

    public static final native int vx_state_sessiongroup_t_total_recorded_frames_get(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar);

    public static final native void vx_state_sessiongroup_t_total_recorded_frames_set(long j, vx_state_sessiongroup_t vx_state_sessiongroup_tVar, int i);

    public static final native String vx_strdup(String str);

    public static final native void vx_string_list_create(int i, long j);

    public static final native void vx_string_list_free(long j);

    public static final native int vx_system_stats_t_ar_source_count_get(long j, vx_system_stats_t vx_system_stats_tVar);

    public static final native void vx_system_stats_t_ar_source_count_set(long j, vx_system_stats_t vx_system_stats_tVar, int i);

    public static final native long vx_system_stats_t_ar_source_free_buffers_get(long j, vx_system_stats_t vx_system_stats_tVar);

    public static final native void vx_system_stats_t_ar_source_free_buffers_set(long j, vx_system_stats_t vx_system_stats_tVar, long j2, vx_stat_sample_t vx_stat_sample_tVar);

    public static final native int vx_system_stats_t_ar_source_poll_count_get(long j, vx_system_stats_t vx_system_stats_tVar);

    public static final native void vx_system_stats_t_ar_source_poll_count_set(long j, vx_system_stats_t vx_system_stats_tVar, int i);

    public static final native long vx_system_stats_t_ar_source_queue_depth_get(long j, vx_system_stats_t vx_system_stats_tVar);

    public static final native void vx_system_stats_t_ar_source_queue_depth_set(long j, vx_system_stats_t vx_system_stats_tVar, long j2, vx_stat_sample_t vx_stat_sample_tVar);

    public static final native int vx_system_stats_t_ar_source_queue_limit_get(long j, vx_system_stats_t vx_system_stats_tVar);

    public static final native void vx_system_stats_t_ar_source_queue_limit_set(long j, vx_system_stats_t vx_system_stats_tVar, int i);

    public static final native int vx_system_stats_t_ar_source_queue_overflows_get(long j, vx_system_stats_t vx_system_stats_tVar);

    public static final native void vx_system_stats_t_ar_source_queue_overflows_set(long j, vx_system_stats_t vx_system_stats_tVar, int i);

    public static final native int vx_system_stats_t_ss_size_get(long j, vx_system_stats_t vx_system_stats_tVar);

    public static final native void vx_system_stats_t_ss_size_set(long j, vx_system_stats_t vx_system_stats_tVar, int i);

    public static final native long vx_system_stats_t_ticker_thread_get(long j, vx_system_stats_t vx_system_stats_tVar);

    public static final native void vx_system_stats_t_ticker_thread_set(long j, vx_system_stats_t vx_system_stats_tVar, long j2, vx_stat_thread_t vx_stat_thread_tVar);

    public static final native long vx_system_stats_t_vp_thread_get(long j, vx_system_stats_t vx_system_stats_tVar);

    public static final native void vx_system_stats_t_vp_thread_set(long j, vx_system_stats_t vx_system_stats_tVar, long j2, vx_stat_thread_t vx_stat_thread_tVar);

    public static final native int vx_uninitialize();

    public static final native void vx_unregister_logging_handler(long j, long j2);

    public static final native void vx_unregister_message_notification_handler(long j, long j2);

    public static final native void vx_user_channel_create(long j);

    public static final native void vx_user_channel_free(long j, vx_user_channel_t vx_user_channel_tVar);

    public static final native String vx_user_channel_t_name_get(long j, vx_user_channel_t vx_user_channel_tVar);

    public static final native void vx_user_channel_t_name_set(long j, vx_user_channel_t vx_user_channel_tVar, String str);

    public static final native String vx_user_channel_t_uri_get(long j, vx_user_channel_t vx_user_channel_tVar);

    public static final native void vx_user_channel_t_uri_set(long j, vx_user_channel_t vx_user_channel_tVar, String str);

    public static final native void vx_user_channels_create(int i, long j);

    public static final native void vx_user_channels_free(long j, int i);

    public static final native void vx_voice_font_create(long j);

    public static final native void vx_voice_font_free(long j, vx_voice_font_t vx_voice_font_tVar);

    public static final native void vx_voice_font_list_create(int i, long j);

    public static final native void vx_voice_font_list_free(long j, int i);

    public static final native String vx_voice_font_t_description_get(long j, vx_voice_font_t vx_voice_font_tVar);

    public static final native void vx_voice_font_t_description_set(long j, vx_voice_font_t vx_voice_font_tVar, String str);

    public static final native String vx_voice_font_t_expiration_date_get(long j, vx_voice_font_t vx_voice_font_tVar);

    public static final native void vx_voice_font_t_expiration_date_set(long j, vx_voice_font_t vx_voice_font_tVar, String str);

    public static final native int vx_voice_font_t_expired_get(long j, vx_voice_font_t vx_voice_font_tVar);

    public static final native void vx_voice_font_t_expired_set(long j, vx_voice_font_t vx_voice_font_tVar, int i);

    public static final native String vx_voice_font_t_font_delta_get(long j, vx_voice_font_t vx_voice_font_tVar);

    public static final native void vx_voice_font_t_font_delta_set(long j, vx_voice_font_t vx_voice_font_tVar, String str);

    public static final native String vx_voice_font_t_font_rules_get(long j, vx_voice_font_t vx_voice_font_tVar);

    public static final native void vx_voice_font_t_font_rules_set(long j, vx_voice_font_t vx_voice_font_tVar, String str);

    public static final native int vx_voice_font_t_id_get(long j, vx_voice_font_t vx_voice_font_tVar);

    public static final native void vx_voice_font_t_id_set(long j, vx_voice_font_t vx_voice_font_tVar, int i);

    public static final native String vx_voice_font_t_name_get(long j, vx_voice_font_t vx_voice_font_tVar);

    public static final native void vx_voice_font_t_name_set(long j, vx_voice_font_t vx_voice_font_tVar, String str);

    public static final native int vx_voice_font_t_parent_id_get(long j, vx_voice_font_t vx_voice_font_tVar);

    public static final native void vx_voice_font_t_parent_id_set(long j, vx_voice_font_t vx_voice_font_tVar, int i);

    public static final native int vx_voice_font_t_status_get(long j, vx_voice_font_t vx_voice_font_tVar);

    public static final native void vx_voice_font_t_status_set(long j, vx_voice_font_t vx_voice_font_tVar, int i);

    public static final native int vx_voice_font_t_type_get(long j, vx_voice_font_t vx_voice_font_tVar);

    public static final native void vx_voice_font_t_type_set(long j, vx_voice_font_t vx_voice_font_tVar, int i);

    public static final native int vx_vxr_file_close(long j);

    public static final native int vx_vxr_file_get_frame_count(long j, long j2);

    public static final native int vx_vxr_file_move_to_frame(long j, int i);

    public static final native int vx_vxr_file_open(String str, String str2, long j);

    public static final native int vx_vxr_file_read_frame(long j, long j2, int i, long j3, long j4);

    public static final native int vx_vxr_file_write_frame(long j, int i, long j2, int i2);

    public static final native long vx_wait_for_message(int i);

    public static final native int vx_xml_to_event(String str, long j, long j2);

    public static final native int vx_xml_to_request(String str, long j, long j2);

    public static final native int vx_xml_to_response(String str, long j, long j2);

    public static final native long xml_to_request(String str);

    static {
        System.loadLibrary("vxaudio-jni");
        System.loadLibrary("sndfile");
        System.loadLibrary("oRTP");
        System.loadLibrary(CABundleHelper.TAG);
        System.loadLibrary("VxClient");
    }

    VxClientProxyJNI() {
    }
}
