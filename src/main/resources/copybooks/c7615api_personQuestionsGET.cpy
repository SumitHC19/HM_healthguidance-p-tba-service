      *
      ******************************************************************
      *    Name - C7615Api.cpy
      *
      *    Description - This copybook contains MEE data. It is
      *                  designed to support HealthGuidence API.
      *
      *    Basit Log
      *
      *    Date      Issue           Description/Feature
      *  --------   -------  -------------------------------------------
      * 02/05/2019  KD97786  Created documentation section.
      * 12/10/2020  LS01258  Retiree Enrollment Changes.
      ******************************************************************
      --  META TAGS
      *@@META GLOBAL : EXTENDS : None.
      *@@META GLOBAL : SERVICE : HM.
      *@@META LS-082-View-Ar : EXCLUDE : EXCLUDE.
      *@@META LS-082-View-1  : EXCLUDE : EXCLUDE.
      *@@META O7615082-SvUtil-Ar  : EXCLUDE : EXCLUDE.
      *@@META LS-082-View-2  : EXCLUDE : EXCLUDE.
      *@@META O7615082-Sv-Ans-Ar  : EXCLUDE : EXCLUDE.
      *@@META LS-082-View-3  : EXCLUDE : EXCLUDE.
      *@@META LS-082-View-4  : EXCLUDE : EXCLUDE.
      *@@META O7615082-Dpnd-Ar  : EXCLUDE : EXCLUDE.
      *@@META LS-082-View-5  : EXCLUDE : EXCLUDE.
      *@@META LS-082-View-6  : EXCLUDE : EXCLUDE.
      *@@MATCHLENGTH O7615082-APIStructure : O7615082-Structure.
      ******************************************************************
      * COPYBOOK GENERATED ON 2019-02-06
      * FOR: GETPRSNGDNCANSWERAPI and UPDTBNFTGDNCANSAPI
      * on PORTAL for API PLATFORM
      ******************************************************************
-@IfDef GenXML

--#HasbroCodeGenStart
--#JavaProperty    subServiceName=GETPRSNGDNCANSWERAPI subServiceVersion=1 
--#JavaProperty    domain=personquestionsGET 
--#JavaProperty    tbaProject=healthguidance-tba-service
--#JavaProperty    foc=7419 focVersion=2 helperVersion=0
--#JavaProperty    marshallerVersion=v2

--#Set Request
      ------------------------------------------------------------------
      --  Input Structure.
      ------------------------------------------------------------------
       01  I7615082-Structure.
            03 I7615082-Act-Ref-Nmbr-Id
                                         @REFNUM    :REFNUMU   :01:P.
            03 I7615082-Plan-Id
                                         @SETID     :SETIDU    :01:P.
      --++++++++++++++++Begin Code to Add++++++++++++++++++++++++++++++  --01258
            03 I7615082-MEE-Gdnc-Cd                                      --01258
                                         @STRING    :STRING30  :01:P.    --01258
      --++++++++++++++++End Code to Add++++++++++++++++++++++++++++++++  --01258

      ------------------------------------------------------------------
      --  Output Structure.
      ------------------------------------------------------------------
--#Set Response
      ------------------------------------------------------------------
      --  7615082 output
      ------------------------------------------------------------------
       01  O7615082-Structure.

            03 O7615082-Plan-id
                                         @SETID     :SETIDU    :01:P.
            03 O7615082-Enrl-Act-ref-id
                                         @REFNUM    :          :01:P.
            03 O7615082-Ques-Cplt-Dt
                                         @DATE      :          :02:P.
      --++++++++++++++++Begin Code to Add++++++++++++++++++++++++++++++  --01258
            03 O7615082-Is-Prior-Cv-Cd                                   --01258
                                         @YNCODE    :          :01:P.    --01258
      --++++++++++++++++End Code to Add++++++++++++++++++++++++++++++++  --01258
            03 O7615082-SvUtil-Ar-Ct
                                         @COUNTER   :UCOUNT40  :01:P.
            03 O7615082-Dpnd-Ar-Ct
                                         @COUNTER   :UCOUNT40  :01:P.
            03 O7615082-Filler-1-Ct
                                         @OTPTFILLCT:OTPTFILLCT:01:P.
            03 O7615082-SvUtil-Ar
                        Occurs 0 To 28 Times
                        Depending on O7615082-SvUtil-Ar-Ct.
                05  O7615082-Cm-Ques-Id
                                 @SETID    :SETIDU     :01:P.
                05  O7615082-Ques-Type
                                 @TEXT     :TEXT60     :01:P.
                05  O7615082-Cm-Lbl-Tx
                                 @TEXT     :TEXT60     :01:P.
                05  O7615082-Ans-type
                                 @TEXT     :TEXT30     :01:P.
                05  O7615082-Sv-Ans-Ar-Ct
                                 @COUNTER  :UCOUNT40   :01:P.
                05 O7615082-Filler-2-Ct
                                   @OTPTFILLCT:OTPTFILLCT:01:P.
                05  O7615082-Sv-Ans-Ar
                        Occurs 0 To 22 Times
                        Depending On O7615082-Sv-Ans-Ar-Ct.
                   07  O7615082-CV-Prsn-Intn-Id
                                 @SYSID    :SYSIDU     :01:P.
                   07  O7615082-Cstm-Sv-Qy
                                 @QUANTITY :QUANTITY4  :01:P.
                   07  O7615082-Prev-Sv-Qy
                                 @QUANTITY :QUANTITY4  :01:P.
                   07  O7615082-Ntnl-Sv-Qy
                                 @QUANTITY :QUANTITY4  :01:P.
      --++++++++++++++++Begin Code to Add++++++++++++++++++++++++++++++  --01258
                   07  O7615082-MEE-Estm-Cd                              --01258
                                 @STRING    :STRING30  :01:P.            --01258
      --++++++++++++++++End Code to Add++++++++++++++++++++++++++++++++  --01258
                   07  O7615082-Filler-3-Ct
                                 @OTPTFILLCT:OTPTFILLCT:01:P.
                05  O7615082-Filler-4-Ct
                                 @OTPTFILLCT:OTPTFILLCT:01:P.
           03  O7615082-Dpnd-Ar
                        Occurs 0 To 21 Times
                        Depending on O7615082-Dpnd-Ar-Ct.
                05  O7615082-Cov-Prsn-intn-Id
                                 @SYSID     :SYSIDU    :01:P.
                05  O7615082-Frst-Nm
                                 @FNAME     :          :01:P.
                05  O7615082-Middle-Nm
                                 @FNAME     :          :01:P.
                05  O7615082-Last-Nm
                                 @FNAME     :          :01:P.
                05  O7615082-Last-Suffix
                                 @STRING    :STRING10  :01:P.
                05  O7615082-Rltn-Cd
                                 @CODE      :CODE2     :01:P.
                05  O7615082-Rltn-Desc-Tx
                                 @STRING    :STRING60  :01:P.
                05  O7615082-Rltn-Trnl-Tx
                                 @TEXT      :TEXT60    :01:P.
                05  O7615082-Age-Qy
                                 @AGE       :          :01:4.
                05  O7615082-Brth-Dt
                                 @DATE      :          :02:P.
                05  O7615082-Sex-Cd
                                 @SEX       :          :01:P.
                05  O7615082-Mtrn-Elig-Cd
                                 @YNCODE    :          :01:P.
                05  O7615082-Filler-5-Ct
                                 @OTPTFILLCT:OTPTFILLCT:01:P.
            03  O7615082-Filler-6-Ct
                                 @OTPTFILLCT:OTPTFILLCT:01:P.

--#HasbroCodeGenEnd
-@EndIf