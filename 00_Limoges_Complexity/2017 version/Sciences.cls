\ProvidesClass{Sciences}[1995/10/27 Perso LaTeX Class]

\DeclareOption*{\PassOptionsToClass{\CurrentOption}{article}}

\ProcessOptions

\LoadClass[a4paper,oneside,final]{article}

\RequirePackage{times}

\RequirePackage[reqno]{amsmath}
\RequirePackage{amssymb,amsthm}
%\RequirePackage{myfrench}
%\RequirePackage{CMPSfonts,psmath}
%
\def\UnivYear#1{\gdef\@UnivYear{#1}}
\def\@UnivYear{\@latex@error{No \noexpand\UnivYear given}\@ehc}
%
\voffset=-5mm
\setlength{\textheight}{23.5cm}
\setlength{\textwidth}{21cm}
\addtolength{\textwidth}{-2in}
\setlength{\topmargin}{0pt}
\setlength{\headheight}{0pt}
\setlength{\headsep}{0pt}
\setlength{\oddsidemargin}{0pt}
\setlength{\marginparwidth}{0pt}
\setlength{\marginparsep}{0pt}
\setlength{\topskip}{0pt}
\setlength{\parindent}{0pt}
%
\newlength{\univwidth}
%
\def\title@box@content{%
  \settowidth{\univwidth}{\normalsize\bfseries\ Universit\'e de Limoges}%
  \null
  \hbox to\textwidth{\bfseries\normalsize
  \vtop{\hsize=\univwidth
       \hbox to\hsize{\hfill Universit\'e de Limoges\hfill}\par
       \hbox to\hsize{\hfill\itshape Facult\'e des Sciences et Techniques\hfill}}%
%      \hbox to\hsize{\hfill MIAS-SM-MASS 1\`ere ann\'ee\hfill}}%
      \hfill Ann\'ee universitaire~\@UnivYear}%
  \begin{center}%
    \vskip 2em%
    {\large\bfseries \@title \par}%
  \end{center}%
  \par%
  \vskip 1.5em\vskip\title@skip@}
%
\newbox\title@box@    \newskip\title@skip@
%
\let\old@maketitle\maketitle
\renewcommand{\maketitle}[1][0cm]{\title@skip@=#1 \relax\old@maketitle}
  \def\@maketitle{\newpage\title@box@content}
%
\renewcommand{\section}{\@startsection {section}{1}{\z@}%
                                   {-3.5ex \@plus -1ex \@minus -.2ex}%
                                   {1.3ex \@plus.1ex}%
                                   {\normalfont\large\bfseries}}
%
\newtheorem{EXO}{Exercice}
%
\newenvironment{exo}{\begin{EXO}\rm }{\end{EXO}}
\newtheorem{theo}{Théorème}
\newtheorem{cor}{Corollaire}
\newtheorem{lemme}{Lemme}
\newtheorem{prop}{Proposition}
\newtheorem{prob}{Problème}
\newtheorem{df}{Définition}[]
\newtheorem{rem}{Remarque}
\newtheorem{exe}{Exemple}
%
\newcounter{question}[EXO]
\newcounter{subquestion}[question]
%
\renewcommand{\thequestion}{\alph{question}}
\renewcommand{\thesubquestion}{\arabic{subquestion}}
%
\newcommand{\ques}{\par\smallskip\refstepcounter{question}%
                   \textbf{\alph{question})}\enspace\ignorespaces}
\newcommand{\subques}{\refstepcounter{subquestion}\par\quad
                   \textbf{\arabic{subquestion})}\enspace\unskip\ignorespaces}
%
\providecommand{\no}{n${}^{\rm o}$}
%

\newcommand{\R}{\mathbb R}
\newcommand{\C}{\mathbb C}
\newcommand{\N}{\mathbb N}
\newcommand{\D}{\mathbb D}
\newcommand{\Z}{\mathbb Z}
\newcommand{\Q}{\mathbb Q}
\newcommand{\F}{\mathbb F}
\newcommand{\K}{\mathbb K}

\endinput
